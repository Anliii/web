package com.web.service.Impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.mapper.EmpMapper;
import com.web.pojo.JobOption;
import com.web.pojo.StuOption;
import com.web.service.ReportService;
import com.web.mapper.StuMapper;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StuMapper stuMapper;
    @Override
    public JobOption getEmpJob() {
        List<Map<String, Object>> list = empMapper.countEmpJob();
        List<String> job = list.stream()
            .map(data -> String.valueOf(data.get("pos")))
            .toList();
        
        List<Integer> count = list.stream()
            .map(data -> ((Number) data.get("num")).intValue())
            .toList();
        
        return new JobOption(job, count);
    }

    @Override
    public List<Map<String, Object>> getEmpGender() {
        return empMapper.countEmpGender();
    }
    @Override
    public List<Map<String, Object>> getStudentDegree() {
        return stuMapper.countStudentDegree();
    }

    @Override
    public StuOption getStudentCount() {
        List<Map<String, Object>> list = stuMapper.countStudentCount();
        List<String> clazzList = list.stream()
            .map(data -> String.valueOf(data.get("name")))
            .toList();
        List<Integer> dataList = list.stream()
            .map(data -> ((Number) data.get("value")).intValue())
            .toList();
        return new StuOption(clazzList, dataList);
    }
}
