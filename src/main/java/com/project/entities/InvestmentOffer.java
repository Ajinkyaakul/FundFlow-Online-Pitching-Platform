package com.project.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class InvestmentOffer {

	  @Column(nullable = false, precision = 15, scale = 2)
	    private BigDecimal amount;

	    @Column(precision = 5, scale = 2)
	    private BigDecimal equityPercentage;

	    @Column(length = 1000)
	    private String message;

	    @Enumerated(EnumType.STRING)
	    private OfferStatus status;

	    private Integer version;

	    private Boolean isCurrent = true;

	    @ManyToOne
	    @JoinColumn(name = "created_by", nullable = false)
	    private User createdBy;

	    @ManyToOne
	    @JoinColumn(name = "negotiation_id", nullable = false)
	    private Negotiation negotiation;

	    @ManyToOne
	    @JoinColumn(name = "parent_offer_id")
	    private InvestmentOffer parentOffer;
}
