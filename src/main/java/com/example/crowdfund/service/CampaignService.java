package com.example.crowdfund.service;

import com.example.crowdfund.dto.CreateCampaignRequest;
import com.example.crowdfund.model.Campaign;
import com.example.crowdfund.repository.CampaignRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CampaignService {
    private final CampaignRepository repo;

    public CampaignService(CampaignRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Campaign createCampaign(CreateCampaignRequest req) {
        Campaign c = new Campaign();
        c.setTitle(req.title);
        c.setDescription(req.description);
        c.setGoalAmount(req.goalAmount);
        c.setImageUrl(req.imageUrl);
        c.setCreatorName(req.creatorName);
        return repo.save(c);
    }

    public List<Campaign> listAll() {
        return repo.findAll();
    }

    public Campaign getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }
}
