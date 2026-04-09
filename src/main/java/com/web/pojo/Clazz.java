package com.web.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

@Data
public class Clazz {
    private Integer id;
    private String name;
    private String room;
    private String beginDate;
    private String endDate;
    private Integer masterId;
    private String masterName;
    private String status;
    private Integer subject;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updateTime;
}

// "id": 7,
//         "name": "黄埔四期",
//         "room": "209",
//         "beginDate": "2023-08-01",
//         "endDate": "2024-02-15",
//         "masterId": 7,
//         "createTime": "2023-06-01T17:51:21",
//         "updateTime": "2023-06-01T17:51:21",
//         "masterName": "纪晓芙",
//         "status": "已开班"
