package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;
    private SneakerService sneakerService;

    @BeforeEach
    void setUp() {
        sneakerService = new SneakerService(sneakerRepository);
    }

}
