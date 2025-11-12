package com.example.crowdfund.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class CampaignResponse {
    public Long id;
    public String title;
    public String description;
    public BigDecimal goalAmount;
    public BigDecimal currentAmount;
    public String imageUrl;
    public String creatorName;
    public String status;
    public OffsetDateTime createdAt;
}
