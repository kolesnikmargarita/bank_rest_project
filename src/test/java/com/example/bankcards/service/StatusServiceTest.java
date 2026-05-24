package com.example.bankcards.service;

import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.StatusEnum;
import com.example.bankcards.repository.StatusRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class StatusServiceTest {

    private final StatusRepository repository = mock(StatusRepository.class);
    private final StatusService service = new StatusService(repository);

    @Test
    void findByName_existingStatus_returnsStatus() {
        Status status = new Status();
        status.setName(StatusEnum.ACTIVATED);

        when(repository.findByName(StatusEnum.ACTIVATED.name())).thenReturn(Optional.of(status));

        Status result = service.findByName(StatusEnum.ACTIVATED.name());
        assertThat(result).isEqualTo(status);
    }

    @Test
    void findByName_nonExistingStatus_throwsException() {
        when(repository.findByName("inactive")).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findByName("inactive"));
    }
}