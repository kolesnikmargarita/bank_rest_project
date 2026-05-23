package com.example.bankcards.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "card_block_request")
@Table(name = "card_block_request")
@Data
public class CardBlockRequest {

    @Id
    @GeneratedValue
    @Column(name = "id")
    private Long id;

    @OneToOne(mappedBy = "block_request")
    private Card card;
}
