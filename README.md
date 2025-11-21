# BBS

This is a simple BBS system implemented with Java, Spring, Hibernate, Struts2, and MySQL.

## 帖子版本管理功能

### 已完成的工作

1. **数据库设计**：创建了`post_version.sql`文件，定义了帖子版本表的结构
2. **实体类设计**：创建了`PostVersion.java`实体类，包含所有表字段的getter和setter方法
3. **DAO层设计**：创建了`PostVersionDao.java`接口和`PostVersionDaoImpl.java`实现类
4. **业务层设计**：创建了`PostVersionBiz.java`接口和`PostVersionBizImpl.java`实现类
5. **控制器层设计**：在`PublishPostAction.java`中添加了版本管理的相关方法
6. **视图层设计**：创建了`version_list.jsp`页面和`auto-save.js`文件
7. **配置文件**：在`applicationContext.xml`、`hibernate.cfg.xml`和`struts.xml`中添加了相关配置

### 待完成的工作

创建post_version表：由于MySQL服务连接问题，post_version表尚未创建。请按照以下步骤手动创建：

1. 打开MySQL命令行工具或MySQL Workbench
2. 连接到MySQL服务器
3. 选择bbs数据库：`use bbs;`
4. 执行post_version.sql文件中的SQL语句

### 使用说明

1. 发布新帖子或编辑现有帖子时，点击"保存草稿"按钮可以保存当前版本
2. 点击"版本管理"按钮可以查看该帖子的所有版本
3. 在版本列表页面，点击"恢复"按钮可以将帖子恢复到指定版本
4. 系统会自动保存草稿，每隔5分钟保存一次

JavaEE课程设计BBS技术论坛
##3月26日更新记录
1、增设我的帖子界面<br/>
2、提供上传头像，信息修改<br/>
3、增加帖子回复界面，美化回复框<br/>
4、修改板块联动，改善发帖功能<br/>

![zhangjianhao](https://github.com/zhangjianhao/BBS/blob/master/screenshot/1.png)<br/>
![zhangjianhao](https://github.com/zhangjianhao/BBS/blob/master/screenshot/2.png)<br/>
![zhangjianhao](https://github.com/zhangjianhao/BBS/blob/master/screenshot/3.png)<br/>

