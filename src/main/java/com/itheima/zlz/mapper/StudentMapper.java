package com.itheima.zlz.mapper;

import com.itheima.zlz.pojo.Student;
import com.itheima.zlz.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    List<Student> List(StudentQueryParam studentQueryParam);

    void insert(Student student);

    Student getById(Integer id);

    void updateById(Student student);

    void deleteById(Integer id);

    void deleteByIds(List<Integer> ids);

    void updateViolationById(Integer id,Integer score);


    @MapKey("id")
    List<Map<String, Object>> countStudentData();

    @MapKey("degree")
    List<Map<String, Object>> countStudentDegreeData();
}
