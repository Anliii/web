package com.web.pojo;

import lombok.Data;

@Data
public class StuQueryParam {
    private String name;
    private Integer degree;
    private Integer clazzId;
    private Integer page;
    private Integer pageSize;
}
