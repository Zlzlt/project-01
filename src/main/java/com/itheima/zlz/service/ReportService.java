package com.itheima.zlz.service;

import com.itheima.zlz.pojo.JobOption;
import com.itheima.zlz.pojo.StudentOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    StudentOption getStudentCountData();

    List<Map<String, Object>> getStudentDegreeData();
}
