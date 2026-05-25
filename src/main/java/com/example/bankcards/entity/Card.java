package com.example.bankcards.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "cards")
@Table(name = "cards")
@Data
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "number", nullable = false, unique = true)
    private String number;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    @Column(name = "validate_period", nullable = false)
    private LocalDate validityPeriod;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private Status status;

    @Column(name = "balance", nullable = false)
    private BigDecimal balance;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "block_request_id")
    private CardBlockRequest blockRequest;
}
