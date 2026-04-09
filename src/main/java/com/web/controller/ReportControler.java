package com.web.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.JobOption;
import com.web.pojo.Result;
import com.web.pojo.StuOption;
import com.web.service.ReportService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@RestController
@RequestMapping("/report")
public class ReportControler {
    @Autowired
    private ReportService reportService;
    @GetMapping("/empJobData")
    public Result countEmpJob() {
        log.info("countEmpJob");
        JobOption jobOption = reportService.getEmpJob();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
        public Result countEmpGender() {
            log.info("countEmpGender");
            List<Map<String, Object>> list = reportService.getEmpGender();
            return Result.success(list);
        }
    
    @GetMapping("/studentDegreeData")
    public Result countStudentDegree() {
        log.info("countStudentDegree");
        List<Map<String, Object>> list = reportService.getStudentDegree();
        return Result.success(list);
    }

    @GetMapping("/studentCountData")
    public Result countStudentCount() {
        StuOption stuOption = reportService.getStudentCount();
        return Result.success(stuOption);
    }
    
}
