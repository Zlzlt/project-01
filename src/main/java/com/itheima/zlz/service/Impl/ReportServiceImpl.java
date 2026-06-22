package com.itheima.zlz.service.Impl;


import com.itheima.zlz.mapper.EmpMapper;
import com.itheima.zlz.mapper.StudentMapper;
import com.itheima.zlz.pojo.JobOption;
import com.itheima.zlz.pojo.StudentOption;
import com.itheima.zlz.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
       List<Map<String,Object>> list = empMapper.countEmpJobData();
       List<Object> jobList=list.stream().map(dataMap->dataMap.get("pos")).collect(Collectors.toList());
       List<Object> dataList=list.stream().map(dataMap->dataMap.get("num")).collect(Collectors.toList());
       return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return  empMapper.countEmpGenderData();
    }

    @Override
    public StudentOption getStudentCountData() {
        List<Map<String, Object>> list = studentMapper.countStudentData();
        List<Object> clazzList=list.stream().map(dataMap->dataMap.get("clazz")).collect(Collectors.toList());
        List<Object> dataList=list.stream().map(dataMap->dataMap.get("num")).collect(Collectors.toList());
        return new StudentOption(clazzList,dataList);
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        List<Map<String, Object>> originList = studentMapper.countStudentDegreeData();
        List<Map<String, Object>> resultList = new ArrayList<>();

        // 2. 转换字段：degree → name  /  num → value
        for (Map<String, Object> map : originList) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", map.get("degree"));
            // 兼容数据库 Long 类型
            Number num = (Number) map.get("num");
            item.put("value", num.intValue());
            resultList.add(item);
        }
        return resultList;
    }


}
