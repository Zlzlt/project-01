package com.itheima.zlz.controller;

import com.itheima.zlz.pojo.Result;
import com.itheima.zlz.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

//    本地磁盘存储
//    @PostMapping("/upload")
//    public Result handleFileUpload(String name,Integer age, MultipartFile file) throws IOException {
//        log.info("文件上传:{},{},{}",name,age,file);
//        String originalFilename = file.getOriginalFilename();
//
//        String extension=originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newFileName= UUID.randomUUID().toString()+extension;
//        //保存文件
//        file.transferTo(new File("D:/upload/"+newFileName));
//        return Result.success();
//    }
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传:{}",file.getOriginalFilename());
        //文件交给OSS存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("文件上传成功:{}",url);
        return Result.success(url);
    }
}
