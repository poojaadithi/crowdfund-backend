package com.example.crowdfund.repository;

import com.example.crowdfund.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    List<Campaign> findByCreatorName(String creatorName);
    List<Campaign> findByStatus(String status);
}
