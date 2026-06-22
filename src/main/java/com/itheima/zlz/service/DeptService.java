package com.itheima.zlz.service;

import com.itheima.zlz.pojo.Dept;

import java.util.List;

public interface DeptService {
   public List<Dept> findAll();

   public void deleteById(Integer id);

   void add(Dept dept);

   Dept selectById(Integer id);

   void update(Dept dept);
}
