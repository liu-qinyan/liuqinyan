---
title: 用 GitHub Pages 免费搭建个人博客
date: 2026-12-02 15:30:00
categories:
  - 技术
tags:
  - Hexo
  - GitHub Pages
  - 教程
---

GitHub Pages 是 GitHub 提供的免费静态网站托管服务，非常适合搭建个人博客。配合 Hexo，可以很方便地写出漂亮的博客。

## 准备工作

- 一个 GitHub 账号
- 本地安装 Node.js 和 Hexo

## 主要步骤

### 1. 初始化项目

```bash
npm install -g hexo-cli
hexo init myblog
cd myblog
npm install
```

### 2. 写文章

```bash
hexo new "我的第一篇文章"
```

在 `source/_posts/` 里找到生成的 Markdown 文件，用你喜欢的编辑器写内容即可。

### 3. 生成与预览

```bash
hexo generate
hexo server
```

打开 `http://localhost:4000` 就能预览。

### 4. 部署

把 `public/` 目录里的静态文件上传到 GitHub 仓库的 `gh-pages` 分支，然后在仓库设置里开启 Pages，选择 `gh-pages` 分支即可。

## 小结

整个过程零成本，而且 GitHub 会帮你处理 HTTPS 和 CDN。对于个人博客来说是非常好的选择。
