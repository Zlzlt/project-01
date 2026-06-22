package com.itheima.zlz.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.zlz.mapper.EmpExprMapper;
import com.itheima.zlz.mapper.EmpMapper;
import com.itheima.zlz.pojo.*;
import com.itheima.zlz.service.EmpLogService;
import com.itheima.zlz.service.EmpService;
import com.itheima.zlz.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        Integer start = (page-1)*pageSize;
//        Long total =empMapper.count();
//        List<Emp> rows = empMapper.list(start,pageSize);
//
//        return new PageResult<Emp>(total, rows);
//    }


    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        List<Emp> empList=empMapper.list(empQueryParam);
        //解析查询结果，并封装
        Page p=(Page) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            List<EmpExpr> exprList=emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                exprList.forEach(expr-> {
                            expr.setEmpId(emp.getId());
                        });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工" + emp);
            empLogService.insertLog(empLog);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);

        empExprMapper.deleteByEmpId(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        empExprMapper.deleteByEmpId(Arrays.asList(emp.getId()));

        List<EmpExpr> exprList=emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr->empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public List<Emp> list() {
        return empMapper.emplist();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp emp1=empMapper.selectByUsernameAndPassword(emp);
        if(emp1!=null){
            //生成JWT令牌
            Map<String,Object> claims=new HashMap<>();
            claims.put("id",emp1.getId());
            claims.put("username",emp1.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            return new LoginInfo(emp1.getId(),emp1.getUsername(),emp1.getName(),jwt);
        }else{
            return null;
        }
    }
}
