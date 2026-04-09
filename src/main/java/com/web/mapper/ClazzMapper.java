package com.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.web.pojo.Clazz;
import com.web.pojo.ClazzQueryParam;

@Mapper
public interface ClazzMapper {

    public List<Clazz> list(ClazzQueryParam clazzQueryParam);

    public void deleteById(Integer id);

    public void insert(Clazz clazz);

    public Clazz selectByPrimaryKey(Integer id);

    public void updateByPrimaryKeySelective(Clazz clazz);

    public List<Clazz> listAll();

}
