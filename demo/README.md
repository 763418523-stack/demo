# Spring Boot + MyBatis 学生管理 Demo

这是一个基于 Spring Boot 3 + MyBatis + H2 的简单学生管理 CRUD 示例。

## 功能

- 查询全部学生
- 根据 ID 查询学生
- 新增学生
- 修改学生
- 删除学生

## 项目结构

```text
src/main/java/com/example/demo
├── DemoApplication.java
├── common
├── controller
├── dto
├── entity
├── exception
├── mapper
└── service
```

## 运行前提

需要本机安装：

- JDK 21
- Maven 3.9+

## 启动

```bash
mvn spring-boot:run
```

启动后访问：

- 接口地址: `http://localhost:8080/students`
- H2 控制台: `http://localhost:8080/h2-console`

H2 连接信息：

- JDBC URL: `jdbc:h2:mem:studentdb`
- User Name: `sa`
- Password: 留空

## 接口示例

### 1. 查询全部学生

```bash
curl http://localhost:8080/students
```

### 2. 根据 ID 查询学生

```bash
curl http://localhost:8080/students/1
```

### 3. 新增学生

```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "王五",
    "age": 20,
    "gender": "男",
    "className": "大数据3班"
  }'
```

### 4. 修改学生

```bash
curl -X PUT http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "张三-已更新",
    "age": 21,
    "gender": "男",
    "className": "软件工程1班"
  }'
```

### 5. 删除学生

```bash
curl -X DELETE http://localhost:8080/students/1
```
