package com.example.crowdfund.controller;

import com.example.crowdfund.dto.CreateCampaignRequest;
import com.example.crowdfund.dto.CampaignResponse;
import com.example.crowdfund.model.Campaign;
import com.example.crowdfund.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/campaigns")
@CrossOrigin(origins = "http://localhost:5173")
public class CampaignController {
    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CampaignResponse> create(@Valid @RequestBody CreateCampaignRequest req) {
        Campaign c = service.createCampaign(req);
        return ResponseEntity.created(URI.create("/api/campaigns/" + c.getId()))
                .body(toDto(c));
    }

    @GetMapping
    public List<CampaignResponse> listAll() {
        return service.listAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CampaignResponse get(@PathVariable Long id) {
        return toDto(service.getById(id));
    }

    private CampaignResponse toDto(Campaign c) {
        CampaignResponse r = new CampaignResponse();
        r.id = c.getId();
        r.title = c.getTitle();
        r.description = c.getDescription();
        r.goalAmount = c.getGoalAmount();
        r.currentAmount = c.getCurrentAmount();
        r.imageUrl = c.getImageUrl();
        r.creatorName = c.getCreatorName();
        r.status = c.getStatus();
        r.createdAt = c.getCreatedAt();
        return r;
    }
}
