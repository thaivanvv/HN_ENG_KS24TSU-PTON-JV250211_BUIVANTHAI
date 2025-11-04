package com.ra.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    private final String cloud_name = "dwys0ymjm";
    private final String api_key = "796614565226176";
    private final String api_secret = "IQ327JOhcAlLhAACeLQIfDuFLBk";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name",cloud_name
        ,"api_key",api_key,"api_secret",api_secret));
    }
}
