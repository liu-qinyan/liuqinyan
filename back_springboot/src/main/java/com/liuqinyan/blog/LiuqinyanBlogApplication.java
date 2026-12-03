package com.liuqinyan.blog;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(value={"com.liuqinyan.blog.mapper"})
public class LiuqinyanBlogApplication
{

    public static void main(String[] args) {
        SpringApplication.run(LiuqinyanBlogApplication.class, args);
    }

}
