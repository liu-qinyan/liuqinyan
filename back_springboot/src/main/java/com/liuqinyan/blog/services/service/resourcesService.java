package com.liuqinyan.blog.services.service;

import com.liuqinyan.blog.pojo.resources;
import com.liuqinyan.blog.pojo.resourcesCategory;

import java.util.List;

public interface resourcesService
{
    List<resources> getAllResources();
    List<resources> getResourcesByCategory(String category);
    resources getResourceById(int id);
    List<resources> getResourcesByText(String text);
    void addResourceVisit(int id);
    void addResource(resources resources);
    void updateResource(resources resources);
    void deleteResourceById(int id);
    List<resourcesCategory> getAllResourcesCategory();
    void addResourcesCategory(resourcesCategory category);
    void updateResourcesCategoryById(resourcesCategory category);
    void deleteResourcesCategoryById(int id);
}
