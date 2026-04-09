package com.web.pojo;

import java.time.LocalDate;



import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class ClazzQueryParam {
    private String name;
    private Integer page;
    private Integer pageSize;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
