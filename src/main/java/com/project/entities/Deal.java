package com.project.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "deals")
public class Deal extends BaseEntity {
	 @Column(nullable = false, precision = 15, scale = 2)
	    private BigDecimal finalAmount;

	    @Column(precision = 5, scale = 2)
	    private BigDecimal finalEquityPercentage;

	    private String status;

	    private LocalDateTime acceptedAt;

	    @OneToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "offer_id", nullable = false, unique = true)
	    private InvestmentOffer investmentOffer;

}
