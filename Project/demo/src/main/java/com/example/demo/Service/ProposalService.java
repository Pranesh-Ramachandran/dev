package com.example.demo.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entitty.Proposal;
import com.example.demo.Entitty.Project;
import com.example.demo.Entitty.User;
import com.example.demo.Repository.ProposalRepository;
import com.example.demo.Repository.ProjectRepository;
import com.example.demo.Repository.UserRepository;

import java.util.List;

@Service
public class ProposalService {
    
    @Autowired
    private ProposalRepository proposalRepository;
    
    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private UserRepository userRepository;

    public List<Proposal> getAllProposals() {
        return proposalRepository.findAll();
    }

    public Proposal getProposalById(Long id) {
        return proposalRepository.findById(id).orElse(null);
    }

    public Proposal saveProposal(Proposal proposal) {
        // Validate project exists
        if (proposal.getProject() == null || proposal.getProject().getId() == null) {
            throw new IllegalArgumentException("Project ID is required");
        }
        
        Project project = projectRepository.findById(proposal.getProject().getId())
                .orElseThrow(() -> new IllegalArgumentException("Project with ID " + proposal.getProject().getId() + " not found"));
        
        // Validate freelancer exists
        if (proposal.getFreelancer() == null || proposal.getFreelancer().getId() == null) {
            throw new IllegalArgumentException("Freelancer ID is required");
        }
        
        User freelancer = userRepository.findById(proposal.getFreelancer().getId())
                .orElseThrow(() -> new IllegalArgumentException("Freelancer with ID " + proposal.getFreelancer().getId() + " not found"));
        
        // Set the validated entities
        proposal.setProject(project);
        proposal.setFreelancer(freelancer);
        
        // Set default status if not provided
        if (proposal.getStatus() == null) {
            proposal.setStatus(Proposal.Status.PENDING);
        }
        
        return proposalRepository.save(proposal);
    }

    public void deleteProposal(Long id) {
        proposalRepository.deleteById(id);
    }
}
