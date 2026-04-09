package com.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.web.pojo.Stu;
import com.web.pojo.StuQueryParam;

@Mapper
public interface StuMapper {

    public List<Stu> list(StuQueryParam param);

    public void deleteBatch(List<Integer> idList);

    public void insert(Stu stu);

    public Stu getById(Integer id);

    public void update(Stu stu);

    public List<Map<String, Object>> countStudentDegree();

    public List<Map<String, Object>> countStudentCount();
}
