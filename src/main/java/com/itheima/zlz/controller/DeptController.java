package com.itheima.zlz.controller;


import com.itheima.zlz.anno.Log;
import com.itheima.zlz.pojo.Dept;
import com.itheima.zlz.pojo.Result;
import com.itheima.zlz.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {
    private static final Logger log= LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
    @GetMapping("/depts")
    public Result SelectAll(){
        log.debug("开始查询...");
        List<Dept> depts = deptService.findAll();
        return Result.success(deptService.findAll());
    }

//    @DeleteMapping("/depts")
//    public Result DeleteById(HttpServletRequest request){
//        String strId=request.getParameter("id");
//        Integer id=Integer.parseInt(strId);
//        deptService.deleteById(id);
//        return Result.success();
//    }

//@DeleteMapping("/depts")
//public Result DeleteById(@RequestParam("id") Integer id){
//    deptService.deleteById(id);
//    return Result.success();
//}

    @Log
    @DeleteMapping("/depts")
    public Result DeleteById(Integer id){
        log.info("删除id为:{}", id);
        try{
            deptService.deleteById(id);
            return Result.success();
        }catch (Exception e){
            return Result.error(e.getMessage());
        }

    }
    @Log
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        log.info("添加部门：{}", dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/depts/{id}")
    public Result selectById(@PathVariable Integer id){
//        System.out.println("根据id查询："+id);
        log.info("根据id查询：{}", id);
        Dept dept = deptService.selectById(id);
        return Result.success(dept);
    }
    @Log
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        log.info("修改部门：{}", dept);
        deptService.update(dept);
        return Result.success();

   }
}
