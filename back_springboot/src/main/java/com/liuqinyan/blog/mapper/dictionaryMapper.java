package com.liuqinyan.blog.mapper;

import com.liuqinyan.blog.pojo.dictionary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface dictionaryMapper
{
    @Select(value = "SELECT * FROM `dict_el_color_type`")
    List<dictionary> getDictElColorType();
}
