package com.payship.payShipService.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDTO {
    private Long employeeId;
    private int daysPresent;
}
