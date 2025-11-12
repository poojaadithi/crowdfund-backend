package com.example.crowdfund.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CreateCampaignRequest {
    @NotBlank
    public String title;

    @NotBlank
    public String description;

    @NotNull
    @DecimalMin("1.00")
    public BigDecimal goalAmount;

    public String imageUrl;

    @NotBlank
    public String creatorName;
}
