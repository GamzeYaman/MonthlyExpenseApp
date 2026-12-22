package com.app.service;

import com.app.dto.SalaryDto;
import com.app.dto.SalarySaveDto;
import com.app.dto.SalarySearchDto;

public interface SalaryService {

    String saveSalary(SalarySaveDto salarySaveDto);

    String updateSalary(Long salaryId, SalarySaveDto salarySaveDto);

    SalaryDto getSalaryInfo(SalarySearchDto salarySearchDto);
}
