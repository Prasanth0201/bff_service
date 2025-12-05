package com.projects.bff_service.configuration;

import feign.Logger;
import feign.Request;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignClientConfig {




        @Bean
        public RequestInterceptor requestInterceptor() {
            return template -> {
                template.header("Content-Type", "application/json");
                template.header("X-App-Token", "my-secret-token");
            };
        }

        @Bean
        public Logger.Level feignLoggerLevel() {
            return Logger.Level.FULL;
        }

        @Bean
        public Request.Options timeoutOptions() {
            return new Request.Options(
                    5000,
                    10000
            );
        }


}
