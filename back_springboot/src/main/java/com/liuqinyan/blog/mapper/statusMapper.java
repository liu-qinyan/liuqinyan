package com.liuqinyan.blog.mapper;

import com.liuqinyan.blog.pojo.status;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface statusMapper
{
    @Select(value="SELECT * FROM STATUS")
    List<status> getAllStatus();
}
