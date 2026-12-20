# java-web-core

![Java](https://img.shields.io/badge/Java-21%2B%20(LTS)-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.4%20(LTS)-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Container-2496ED?style=flat-square&logo=docker&logoColor=white)
![Conventional Commits](https://img.shields.io/badge/Commits-Conventional-FE5196?style=flat-square&logo=conventionalcommits&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

面向 Java 后端工程实践的 **现代 JavaWeb 与 Spring Boot 全链路实战代码库**，完整覆盖前后端异步交互、Maven 工程构建、JDBC/MyBatis 持久化、Tlias 企业级后台核心业务、Spring 底层原理及 Linux/Docker 容器化部署。

> 本仓库按现代后端学习主线持续迭代构建，基于 JDK 21 (LTS) 与 Spring Boot 3.x 实现前后端分离架构；纯 MySQL 底层实验独立沉淀于 `mysql-core`。

## Module Architecture

| Module                            | Core Topics                                       | Engineering Focus                                   |
|:----------------------------------|:--------------------------------------------------|:----------------------------------------------------|
| `m01-frontend-vue-ajax`           | HTML/CSS、JS 核心语法、Vue 基础与 Ajax 异步交互                | 掌握前后端分离通信链路与 JSON 请求调试，为后端联调打基础（速通定位）               |
| `m02-maven-web-basics`            | Maven 依赖与生命周期、Web/HTTP 基础、Spring Boot Web 入门      | 规范项目构建与分层解耦，掌握请求参数绑定与 RESTful 接口设计                  |
| `m03-jdbc-mybatis-persistence`    | JDBC 底层原语、MyBatis 映射与动态 SQL、Spring Boot 数据源整合      | 理解 JDBC 到持久层框架的演进与防 SQL 注入（`#{}`），打通 Java 与 MySQL 交互 |
| `m04-tlias-backend-core`          | 部门管理、多表关系、员工管理、事务管理、文件上传、登录认证（JWT）与 Spring AOP    | 落地完整企业级业务闭环，串联声明式事务回滚、拦截鉴权与动态代理（AOP）                |
| `m05-spring-principles-maven-adv` | Spring 原理篇（Bean 生命周期/自动装配）、Maven 高级分模块继承与聚合       | 穿透框架黑盒，对接反射/动态代理底层并实践企业级多模块工程管理                     |
| `m06-vue-engineering-docker`      | Vue 工程化联调、Tlias 全栈联调验证、Linux 运维基础与 Docker 容器化部署   | 打通打包构建、镜像编排（`Dockerfile`/Compose）与上线部署的最后一公里        |

## Project Structure

```text
java-web-core
├── m01-frontend-vue-ajax/            # 前端基础三件套、Vue 与 Ajax 异步交互
├── m02-maven-web-basics/             # Maven 构建、HTTP 与 Spring Boot Web 入门
├── m03-jdbc-mybatis-persistence/     # JDBC 底层、MyBatis 与 Spring Boot 持久层整合
├── m04-tlias-backend-core/           # Tlias 核心业务、事务、文件上传、JWT 与 AOP
├── m05-spring-principles-maven-adv/  # Bean/Spring 自动装配原理与 Maven 高级继承
└── m06-vue-engineering-docker/       # Vue 工程化联调、Linux 与 Docker 容器化部署
```

## Environment

- **JDK**: Java 21 (LTS)
- **Build Tool**: Apache Maven 3.9+
- **Framework**: Spring Boot 3.x / MyBatis
- **Database & Infra**: MySQL 8.4 (LTS) / Linux / Docker