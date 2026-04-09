package com.web.service;

import java.util.List;

import com.web.pojo.Clazz;
import com.web.pojo.ClazzQueryParam;
import com.web.pojo.PageResult;

public interface ClazzService {

    PageResult<Clazz> getPage(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    void save(Clazz clazz);

    Object getById(Integer id);

    void update(Clazz clazz);

    List<Clazz> list();

}
