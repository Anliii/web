package com.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.web.pojo.OperateLog;

@Mapper
public interface LogMapper {
    
    /**
     * 分页查询日志
     * @param start 起始位置
     * @param pageSize 每页大小
     * @return 日志列表
     */
    List<OperateLog> list(Integer start, Integer pageSize);
    
    /**
     * 获取日志总数
     * @return 总记录数
     */
    Long count();
    
    /**
     * 插入日志
     * @param log 日志对象
     */
    void insert(OperateLog log);
}