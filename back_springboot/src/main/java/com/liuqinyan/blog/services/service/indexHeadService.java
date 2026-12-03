package com.liuqinyan.blog.services.service;

import com.liuqinyan.blog.pojo.languageText;

import java.util.List;

public interface indexHeadService
{
    List<languageText> getAllIndexHead();
    List<languageText> getAllIndexHeadTitle();
    void setIndexHead(List<languageText> list);
    void setIndexHeadTitle(List<languageText> list);
}
