package com.project.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "negotiations")
public class Negotiation extends BaseEntity {
	 private String status;

	    private LocalDateTime startedAt;

	    @ManyToOne
	    @JoinColumn(name = "investor_id", nullable = false)
	    private User investor;

	    @ManyToOne
	    @JoinColumn(name = "startup_id", nullable = false)
	    private Startup startup;
}
