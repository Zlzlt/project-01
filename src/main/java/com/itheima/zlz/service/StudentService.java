package com.itheima.zlz.service;

import com.itheima.zlz.pojo.PageResult;
import com.itheima.zlz.pojo.Student;
import com.itheima.zlz.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Options;

import java.util.List;

public interface StudentService {
    @Options(useGeneratedKeys = true,keyProperty = "id")
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);

    Student getInfo(Integer id);

    void update(Student student);

    void delete(List<Integer> ids);

    void violation(Integer id,Integer score);
}
