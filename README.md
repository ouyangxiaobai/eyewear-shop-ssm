# 个性化眼镜线上销售系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/51864) · [GitHub](https://github.com/ouyangxiaobai/eyewear-shop-ssm) · [Gitee](https://gitee.com/asdfasdasdfe/eyewear-shop-ssm)

采用眼镜商城源码与 glasses 数据库。前台按类别浏览商品，通过详情页选择并加入购物车，管理端维护商品、分类和订单。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 管理登录

![管理登录](docs/1.png)

### 眼镜详情

![眼镜详情](docs/2.png)

### 购物车

![购物车](docs/3.png)

### 商品维护

![商品维护](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 22 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE glasses CHARACTER SET utf8mb4;
USE glasses;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8，将 src 设为源码及资源目录，WebContent 设为 Web 根目录。按依赖清单补齐类库后部署到 Tomcat 8.5。 在 [连接配置](src/db.properties) 设置 user_name 和 user_pwd，另为 DBManager 与 CommDAO 设置 DB_USERNAME、DB_PASSWORD 环境变量。支付参数已清空，原有固定密码重置改用随机值，需由本地管理员另设新口令。门户可从 welcome.jsp 和 index.jsp 检查。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

若 Tomcat 使用 8080 端口，部署上下文设为 `/ssm_zxncpshop`，访问 `http://localhost:8080/ssm_zxncpshop/`。
请勿将本机数据库口令提交到仓库。

## 功能检查

用测试商品维护一款镜架，检查图片和价格。加入购物车并修改数量，在订单确认前核对小计。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
classes12.jar
com.springsource.org.aopalliance-1.0.0.jar
com.springsource.org.aspectj.weaver-1.6.8.RELEASE.jar
commons-collections-3.1.jar
commons-dbcp-1.4.jar
commons-fileupload-1.2.2.jar
commons-io-1.3.2.jar
commons-lang3-3.1.jar
commons-logging-1.1.1.jar
commons-pool-1.6.jar
commons-uti-1.0.0.jar
commons-util-1.0.0.jar
fastjson-1.2.35.jar
gson-2.8.6.jar
jackson-annotations-2.8.0.jar
jackson-core-2.8.5.jar
jackson-core-asl-1.9.13.jar
jackson-databind-2.8.5.jar
jackson-mapper-asl-1.9.13.jar
javax.servlet-api-3.1.0.jar
jcommon-1.0.12.jar
jfreechart-1.0.9.jar
jspsmartupload.jar
jsqlparser-1.3.jar
jstl.jar
jtds1.2.jar
jxl.jar
log4j-1.2.16.jar
mail.jar
mybatis-3.1.1.jar
mybatis-spring-1.1.1.jar
mysql-connector-java-8.0.17.jar
org.json.jar
pagehelper-5.0.0.jar
poi-3.0.1.jar
servlet-api.jar
spring-aop-4.3.0.RELEASE.jar
spring-aspects-4.3.0.RELEASE.jar
spring-beans-4.3.0.RELEASE.jar
spring-context-4.3.0.RELEASE.jar
spring-context-support-4.3.0.RELEASE.jar
spring-core-4.3.0.RELEASE.jar
spring-expression-4.3.0.RELEASE.jar
spring-instrument-4.3.0.RELEASE.jar
spring-instrument-tomcat-4.3.0.RELEASE.jar
spring-jdbc-4.3.0.RELEASE.jar
spring-jms-4.3.0.RELEASE.jar
spring-messaging-4.3.0.RELEASE.jar
spring-orm-4.3.0.RELEASE.jar
spring-oxm-4.3.0.RELEASE.jar
spring-test-4.3.0.RELEASE.jar
spring-tx-4.3.0.RELEASE.jar
spring-web-4.3.0.RELEASE.jar
spring-webmvc-4.3.0.RELEASE.jar
spring-webmvc-portlet-4.3.0.RELEASE.jar
spring-websocket-4.3.0.RELEASE.jar
standard.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
