package com.liuqinyan.blog.services.service;

import com.liuqinyan.blog.pojo.languageText;

import java.util.List;

public interface indexAboutService
{
    List<languageText> getAllIndexAbout();
    void setIndexAbout(List<languageText> list);
}
