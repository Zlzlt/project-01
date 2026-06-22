package com.itheima.zlz.service;

import com.itheima.zlz.pojo.Emp;
import com.itheima.zlz.pojo.EmpQueryParam;
import com.itheima.zlz.pojo.LoginInfo;
import com.itheima.zlz.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    List<Emp> list();

    LoginInfo login(Emp emp);
}
