package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class SneakerServiceTest {

    @Mock
    private SneakerRepository gameRepository;

}
