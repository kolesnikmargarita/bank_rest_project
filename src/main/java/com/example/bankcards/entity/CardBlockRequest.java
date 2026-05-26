package com.example.bankcards.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "card_block_requests")
@Table(name = "card_block_requests")
@Data
public class CardBlockRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToOne(mappedBy = "blockRequest")
    private Card card;
}
