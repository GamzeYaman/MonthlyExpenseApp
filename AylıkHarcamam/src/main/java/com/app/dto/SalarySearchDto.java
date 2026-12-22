package com.app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Month;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SalarySearchDto extends SearchFormDto {
    private String citizenId;
    private short salaryYear;
    private Month salaryMonth;
}
