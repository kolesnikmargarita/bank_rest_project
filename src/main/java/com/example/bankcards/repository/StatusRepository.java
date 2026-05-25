package com.example.bankcards.repository;

import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StatusRepository extends JpaRepository<Status, Long> {

    Optional<Status> findByName(StatusEnum name);
}
