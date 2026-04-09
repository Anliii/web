package com.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.web.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import com.web.utils.OssService;   

@RestController
@RequestMapping("/upload")
@Slf4j
public class UploadController {
    @Autowired
    private OssService ossService;

    @PostMapping
    public Result upload(@RequestParam("file") MultipartFile file) {
        log.info("upload...,{}", file.getOriginalFilename());
        return Result.success(ossService.upload(file));
    }
}
