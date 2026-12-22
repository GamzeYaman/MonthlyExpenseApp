package com.app.dto;

import java.math.BigDecimal;

public record SalaryDto(String salaryMonth, short salaryYear, BigDecimal salaryAmount) {
}
