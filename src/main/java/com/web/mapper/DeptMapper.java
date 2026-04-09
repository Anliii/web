package com.web.mapper;


import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.web.pojo.Dept;

@Mapper
public interface DeptMapper {
    /**
     * 获取所有部门
     * @return 部门列表
     */
    @Select("select id, name, create_time as createTime, update_time as updateTime from dept")
    List<Dept> getAll();
    /**
     * 根据ID删除部门
     * @param id 部门ID
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);
    
    /**
     * 新增部门
     * @param dept 部门对象
     */
    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void insert(Dept dept);

    /**
     * 根据ID获取部门
     * @param id 部门ID
     * @return 部门对象
     */
    @Select("select id, name, create_time as createTime, update_time as updateTime from dept where id = #{id}")
    Dept getById(Integer id);

    /**
     * 更新部门
     * @param dept 部门对象
     */
    @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
