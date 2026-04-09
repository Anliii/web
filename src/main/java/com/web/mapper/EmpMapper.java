package com.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import com.web.pojo.Emp;
import com.web.pojo.EmpQueryParam;

@Mapper
public interface EmpMapper {
    // @Select("select emp.*, dept.name deptName from emp left join dept on emp.dept_id = dept.id limit #{start}, #{pageSize}")
    // public List<Emp> list(Integer start, Integer pageSize);

    // @Select("select count(*) from emp")
    // public Long count() ;
    public List<Emp> list(EmpQueryParam param);

    @Options(useGeneratedKeys = true, keyProperty = "id")  // 主键返回
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)  values (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    public void insert(Emp emp);

    public void delete(List<Integer> ids);

    public Emp selectByPrimaryKey(Integer id);

    public void updateById(Emp emp);
    
    /*
     * 统计员工职位人数
     */
    public List<Map<String, Object>> countEmpJob();

    public List<Map<String, Object>> countEmpGender();

    public Emp selectByUsernameAndPassword(Emp emp);
}
