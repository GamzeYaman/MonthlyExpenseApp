package com.app.controller;

import com.app.common.RestResponse;
import com.app.dto.SalaryDto;
import com.app.dto.SalarySaveDto;
import com.app.dto.SalarySearchDto;
import com.app.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/salary")
public class SalaryController {

    private final SalaryService salaryService;

    @PostMapping
    public ResponseEntity<RestResponse<String>> saveSalary(@RequestBody SalarySaveDto salarySaveDto) {
        return ResponseEntity.ok(RestResponse.of(salaryService.saveSalary(salarySaveDto)));
    }

    @PutMapping("/{salaryId}")
    public ResponseEntity<RestResponse<String>> updateSalary(@PathVariable Long salaryId, @RequestBody SalarySaveDto salarySaveDto) {
        return ResponseEntity.ok(RestResponse.of(salaryService.updateSalary(salaryId, salarySaveDto)));
    }

    @PostMapping("/{citizenId}/{salaryYear}-{salaryMonth}")
    public ResponseEntity<RestResponse<SalaryDto>> getSalaryInfo(
            @RequestBody SalarySearchDto salarySearchDto,
            @PathVariable String citizenId,
            @PathVariable short salaryYear,
            @PathVariable int salaryMonth
    ) {
        return ResponseEntity.ok(RestResponse.of(salaryService.getSalaryInfo(salarySearchDto)));
    }
}
