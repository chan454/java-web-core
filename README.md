# java-web-core

![Java](https://img.shields.io/badge/Java-21%2B%20(LTS)-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Conventional Commits](https://img.shields.io/badge/Commits-Conventional-FE5196?style=flat-square&logo=conventionalcommits&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

面向 Java 后端工程实践的 **JavaWeb 与 Spring Boot Web 核心实战代码库**，聚焦 Maven 工程构建、HTTP 协议与三层架构解耦、MyBatis 数据持久化、JWT 认证拦截、AOP 与声明式事务及企业级后端管理系统综合实战。

> 本仓库按专题模块持续迭代构建，基于 JDK 21 (LTS)、Maven 与 Spring Boot 3.x 构建现代前后端分离 Web 后端，跳过过时的 JSP 与冗余原生 XML 配置。

## Module Architecture

| Module                     | Core Topics                                | Engineering Focus                            |
|:---------------------------|:-------------------------------------------|:---------------------------------------------|
| `m01-maven-http-basics`    | Maven 依赖与生命周期、HTTP 协议、前端联调与 Ajax/Axios 基础  | 规范多模块 POM 管理、理解请求/响应报文与前后端分离交互机制             |
| `m02-springboot-web-ioc`   | Spring Boot Web 入门、RESTful API、三层架构与 IoC/DI | 掌握请求参数绑定、统一响应封装及基于反射的解耦与依赖注入                 |
| `m03-mybatis-persistence`  | MyBatis 注解与 XML 映射、动态 SQL、多表联查与分页插件        | 杜绝 SQL 注入（`#{}` vs `${}`），打通 Java 与 MySQL 持久层 |
| `m04-auth-aop-transaction` | Cookie/Session 与 JWT 令牌、拦截器、全局异常处理、AOP 与事务  | 实现无状态鉴权、统一异常兜底，落地动态代理（AOP）与事务回滚控制            |
| `m05-tlias-management`     | 企业级后台管理系统综合实战（部门/员工管理、文件上传、日志统计）           | 串联全套 Web + MySQL 工程规范，完成从表设计到接口联调的完整闭环       |

## Project Structure

```text
java-web-core
├── m01-maven-http-basics/     # Maven 构建、HTTP 协议与前后端交互基础
├── m02-springboot-web-ioc/    # Spring Boot Web、RESTful 与 IoC/DI 解耦
├── m03-mybatis-persistence/   # MyBatis 持久层与动态 SQL 实战
├── m04-auth-aop-transaction/  # JWT 鉴权、拦截器、AOP 与声明式事务
└── m05-tlias-management/      # 企业级后台管理系统综合大作业实战
```

## Environment

- **JDK**: Java 21 (LTS)
- **Build Tool**: Apache Maven 3.9+
- **Framework**: Spring Boot 3.x / MyBatis
- **Database**: MySQL 8.4 (LTS)