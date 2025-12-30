package com.emerging_five.managment.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class ProjectConfig {

@Bean
public Cloudinary getCloudinary() {
    Map config = new HashMap();
    config.put("cloud_name", "dcnlmcvrr");
    config.put("api_key", "264847986489812");
    config.put("api_secret", "b5s_kkTn2C0XeD1eli3D92-R-Xw");
    config.put("secure", true);
    return new Cloudinary(config);
}
}
