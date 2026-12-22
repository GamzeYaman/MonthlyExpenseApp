package com.app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Month;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SalarySaveDto {
    private BigDecimal salaryAmount;
    private int salaryYear;
    private Month salaryMonth;
    private String citizenId; //TODO security eklenince sessiondan alınabilir
}
