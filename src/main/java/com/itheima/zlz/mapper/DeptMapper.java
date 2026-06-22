package com.itheima.zlz.mapper;

import com.itheima.zlz.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    //方式一：手动封装
//    @Results({
//          @Result(property = "createTime",column = "create_time"),
//          @Result(property = "updateTime",column = "update_time")
//    })
    //方式二：起别名
//    @Select("select id,name,create_time createTime,update_time  updateTime from dept order by update_time desc")
    @Select("select id,name,create_time,update_time from dept order by update_time desc")
    public List<Dept> findAll();

    @Delete("delete from dept where id = #{id}")
    public void deleteById(Integer id);

    @Insert("insert into dept(name,create_time,update_time) values (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

    @Select("select id,name,create_time,update_time from dept where id = #{id}")
    Dept selectById(Integer id);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);

    @Select("select count(*) from emp  where dept_id = #{id}")
    Integer empCount(Integer id);
}
