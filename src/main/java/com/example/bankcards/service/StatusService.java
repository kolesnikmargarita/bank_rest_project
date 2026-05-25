package com.example.bankcards.service;

import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.StatusEnum;
import com.example.bankcards.repository.StatusRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository statusRepository;

    public Status findByName(StatusEnum statusEnum) {
        Optional<Status> optionalStatus = statusRepository.findByName(statusEnum);

        if(optionalStatus.isEmpty()) {
            throw new EntityNotFoundException("incorrect status");
        }

        return optionalStatus.get();
    }
}
