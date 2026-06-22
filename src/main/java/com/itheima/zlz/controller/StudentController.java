package com.itheima.zlz.controller;

import com.itheima.zlz.pojo.PageResult;
import com.itheima.zlz.pojo.Result;
import com.itheima.zlz.pojo.Student;
import com.itheima.zlz.pojo.StudentQueryParam;
import com.itheima.zlz.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("{}",studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学生{}",student);
        studentService.add(student);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("获取学生{}",id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学生{}",student);
        studentService.update(student);
        return Result.success();
    }
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学生{}",ids);
        studentService.delete(ids);
        return Result.success();
    }
    //违纪扣分
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id,@PathVariable Integer score){
        log.info("学生{}违纪扣分{}",id,score);
        studentService.violation(id,score);
        return Result.success();
    }

}
