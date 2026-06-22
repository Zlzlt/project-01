package com.itheima.zlz.mapper;

import com.itheima.zlz.pojo.Clazz;
import com.itheima.zlz.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClazzMapper {

    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,create_time,update_time) " +
                    "values(#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);


    @Select("select * from clazz where id=#{id}")
    Clazz getById(Integer id);

    void updateById(Clazz clazz);

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    @Select("select id, name from clazz")
    List<Clazz> selectList();

    @Select("select count(*) from student where clazz_id = #{id}")
    Integer countStudent(Integer id);
}
