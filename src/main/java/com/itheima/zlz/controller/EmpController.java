package com.itheima.zlz.controller;

import com.itheima.zlz.pojo.Emp;
import com.itheima.zlz.pojo.EmpQueryParam;
import com.itheima.zlz.pojo.PageResult;
import com.itheima.zlz.pojo.Result;
import com.itheima.zlz.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(EmpQueryParam empQueryParam)

    {
        log.info("{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("保存员工{}",emp);
        empService.save(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工{}",ids);
        empService.delete(ids);
        return  Result.success();
    }
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("获取员工{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);

        }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("更新员工{}", emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("获取员工列表");
        List<Emp>list=empService.list();
        return Result.success(list);
    }
}
