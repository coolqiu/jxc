package com.abc.jxc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@MapperScan("com.abc.jxc.Dao")
@ServletComponentScan
public class JxcBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(JxcBootApplication.class, args);
    }

}
