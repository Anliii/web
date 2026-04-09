package com.web.service;


import java.util.List;

import com.web.pojo.Emp;
import com.web.pojo.EmpQueryParam;
import com.web.pojo.LoginInfo;
import com.web.pojo.PageResult;

public interface EmpService {

    PageResult<Emp> getPage(EmpQueryParam param);

    void insert(Emp emp);

    void delete(List<Integer> ids);

    Emp getById(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
