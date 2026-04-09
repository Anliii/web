package com.web.service;

import com.web.pojo.OperateLog;
import com.web.pojo.PageResult;

public interface LogService {
    
    /**
     * 分页查询日志
     * @param page 页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageResult<OperateLog> getPage(Integer page, Integer pageSize);
    
    /**
     * 记录日志
     * @param log 日志对象
     */
    void insert(OperateLog log);
}