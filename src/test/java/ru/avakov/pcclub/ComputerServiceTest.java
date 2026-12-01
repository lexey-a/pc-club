package ru.avakov.pcclub;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.avakov.pcclub.entity.Zone;
import ru.avakov.pcclub.exception.ComputerNotFoundException;
import ru.avakov.pcclub.exception.ComputerNumberAlreadyExistException;
import ru.avakov.pcclub.mapper.ComputerMapper;
import ru.avakov.pcclub.repository.ComputerRepository;
import ru.avakov.pcclub.service.ComputerService;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.fail;

@ExtendWith(MockitoExtension.class)
public class ComputerServiceTest {
    @Mock
    private ComputerRepository computerRepository;

    @Mock
    private ComputerMapper computerMapper;

    @InjectMocks
    private ComputerService computerService;

    @Test
    void testCreateComputerForAlreadyExistingId(){
        when(computerRepository.existsByNumber("1")).thenReturn(true);

        try {
            computerService.create("1", Zone.BASE, new BigDecimal(111.00));
            fail("Исключение по дубликату id не сработало");
        } catch (ComputerNumberAlreadyExistException ignored){}
    }

    @Test
    void testGetComputerWithNonExistingId(){
        when(computerRepository.findById(1L)).thenReturn(Optional.empty());

        try {
            computerService.getById(1L);
            fail("Исключение по несуществующему id не сработало");
        } catch (ComputerNotFoundException ignored){}
    }
}