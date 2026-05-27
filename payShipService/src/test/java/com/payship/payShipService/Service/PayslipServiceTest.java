package com.payship.payShipService.Service;

import com.payship.payShipService.Dto.AttendanceDTO;
import com.payship.payShipService.Dto.EmployeeDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class PayslipServiceTest {

    @InjectMocks
    private PayslipService service;

    @Mock
    private RestTemplate restTemplate;

    @Test
    public void testSalary() {

        Long id = 1L;

        EmployeeDTO emp = new EmployeeDTO(id, "Aakash", 30000);
        AttendanceDTO att = new AttendanceDTO(id, 20);

        Mockito.when(restTemplate.getForObject(
                Mockito.contains("employee"),
                Mockito.eq(EmployeeDTO.class)
        )).thenReturn(emp);

        Mockito.when(restTemplate.getForObject(
                Mockito.contains("attendance"),
                Mockito.eq(AttendanceDTO.class)
        )).thenReturn(att);

        double result = service.calculateSalary(id);

        assertEquals(20000, result);
    }
}