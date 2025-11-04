package com.ra.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class UploadFile {
    @Autowired
    private Cloudinary cloudinary;

    public String uploadFile(MultipartFile file){
        String fileName = file.getOriginalFilename();

        if(fileName != null && !fileName.isEmpty() && file.getOriginalFilename().contains(".")){
            fileName = fileName.substring(fileName.lastIndexOf("."));
        }

        Map resultParam = ObjectUtils.asMap("public_id",fileName);

        try{
            Map resultCloud = cloudinary.uploader().upload(file.getBytes(),resultParam);
            return  resultCloud.get("url").toString();
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
