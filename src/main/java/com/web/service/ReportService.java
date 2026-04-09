package com.web.service;

import java.util.List;
import java.util.Map;

import com.web.pojo.JobOption;
import com.web.pojo.StuOption;

public interface ReportService {

    JobOption getEmpJob();

    List<Map<String, Object>> getEmpGender();

    List<Map<String, Object>> getStudentDegree();

    StuOption getStudentCount();

}
