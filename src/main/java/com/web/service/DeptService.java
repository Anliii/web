package com.web.service;

import java.util.List;

import com.web.pojo.Dept;

public interface DeptService {

    List<Dept> getAll();

    void deleteById(Integer id);

    void insert(Dept dept);

    Dept getById(Integer id);

    void update(Dept dept);

}
