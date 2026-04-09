package com.web.utils;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.OSSClientBuilder;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.transport.BinaryData;

@Service
public class OssService {
    @Autowired
    private OssProperties ossProperties;

    public String upload(MultipartFile file) {
        var provider = new EnvironmentVariableCredentialsProvider();
        OSSClientBuilder builder = OSSClient.newBuilder()
                .credentialsProvider(provider)
                .region(ossProperties.getRegion())
                .endpoint(ossProperties.getEndpoint());
        String BUCKET = ossProperties.getBucket();

        try (OSSClient client = builder.build()) {
            String originalFilename = file.getOriginalFilename();
            String safeFileName = StringUtils.hasText(originalFilename) ? originalFilename : "file";
            String fileName = UUID.randomUUID() + "_" + safeFileName;

            PutObjectRequest request = PutObjectRequest.newBuilder()
                    .bucket(BUCKET)
                    .key(fileName)
                    .body(BinaryData.fromBytes(file.getBytes()))
                    .build();

            client.putObject(request);

            return ossProperties.getEndpoint()
                    .replace("https://", "https://" + BUCKET + ".")
                    + "/" + fileName;
        } catch (Exception e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }
}
