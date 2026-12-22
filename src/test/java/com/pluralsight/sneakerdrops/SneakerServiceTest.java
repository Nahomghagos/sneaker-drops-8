package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;
    private SneakerService sneakerService;

    @BeforeEach
    void setUp() {
        sneakerService = new SneakerService(sneakerRepository);
    }
    @Test
    void getById_ExistingId_ReturnsSneaker() {
        // Arrange
        Sneaker sneaker = new Sneaker(1, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false);
        when(sneakerRepository.findById(1)).thenReturn(Optional.of(sneaker));

        // Act
        Sneaker actual = sneakerService.getById(1);

        // Assert
        assertEquals("Air Max 90", actual.getModel());
    }
    @Test
    void getById_UnknownId_ReturnsSneaker() {
        // Arrange
        Sneaker sneaker = new Sneaker(1, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false);
        when(sneakerRepository.findById(999)).thenReturn(Optional.empty());

        // Act
        Sneaker actual = sneakerService.getById(999);

        // Assert
        assertNull(actual);
    }
    @Test
void create_DuplicateSneaker_ReturnsNullAndSavesNothing(){
        //Arrange
        Sneaker sneaker = new Sneaker(0, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false);
        when(sneakerRepository.existsByTitle("Nike")).thenReturn(true);

        //Act

        //Assert

    }

}
