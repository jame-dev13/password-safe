package com.jame.safepassword.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

   @Override
   public void addCorsMappings(CorsRegistry registry) {
      registry.addMapping("/api/**")
         .allowedOrigins("*")
         .allowedHeaders(
            "Origin", "Content-Type", "Accept", "Authorization",
            "Access-Control-Request-Method", "Access-Control-Request-Headers")
         .allowedMethods("GET", "OPTIONS");
   }

   @Override
   public void addResourceHandlers(ResourceHandlerRegistry registry) {
      registry.addResourceHandler(
            "/tests/**",
            "/css/**",
            "/js/**",
            "/img/**")
         .addResourceLocations(
            "classpath:/static/tests/",
            "classpath:/static/css/",
            "classpath:/static/js/",
            "classpath:/static/img/");
   }
}
