package com.upf.readersblog;

import com.upf.readersblog.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class ReadersblogApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReadersblogApplication.class, args);
    }
}
