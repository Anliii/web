package com.web.service;


import java.util.List;

import com.web.pojo.PageResult;
import com.web.pojo.Stu;
import com.web.pojo.StuQueryParam;

public interface StuService {
    PageResult<Stu> list(StuQueryParam param);

    void delete(List<Integer> idList);

    void insert(Stu stu);

    Stu getById(Integer id);

    void update(Stu stu);
    
    void updateViolation(Integer id, Integer score);
}
