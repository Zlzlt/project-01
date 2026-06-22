package com.itheima.zlz.service;

import com.itheima.zlz.pojo.Clazz;
import com.itheima.zlz.pojo.ClazzQueryParam;
import com.itheima.zlz.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void add(Clazz clazz);

    Clazz getInfo(Integer id);

    void update(Clazz clazz);

    void delete(Integer id);

    List<Clazz> list();
}
