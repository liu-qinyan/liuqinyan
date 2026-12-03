package com.liuqinyan.blog.mapper;

import com.liuqinyan.blog.pojo.manageMenuList;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface manageMenuMapper
{
    @Select(value = "SELECT * FROM `manage-navlist`")
    List<manageMenuList> getAllManageMenu();
}
