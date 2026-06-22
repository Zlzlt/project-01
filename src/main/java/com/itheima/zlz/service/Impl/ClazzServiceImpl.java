package com.itheima.zlz.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.zlz.mapper.ClazzMapper;
import com.itheima.zlz.pojo.Clazz;
import com.itheima.zlz.pojo.ClazzQueryParam;
import com.itheima.zlz.pojo.EmpQueryParam;
import com.itheima.zlz.pojo.PageResult;
import com.itheima.zlz.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());
        List<Clazz> clazzList=clazzMapper.list(clazzQueryParam);
        Page p=(Page) clazzList;
        return new PageResult<Clazz>(p.getTotal(),p.getResult());
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    @Override
    public void delete(Integer id) {
        Integer studentCount=clazzMapper.countStudent(id);
        if(studentCount>0){
            throw new RuntimeException("该班级有学生，不能删除");
        }
        clazzMapper.deleteById(id);
    }

    @Override
    public List<Clazz> list() {
        List<Clazz> clazzList = clazzMapper.selectList();
        return clazzList;
    }


}
