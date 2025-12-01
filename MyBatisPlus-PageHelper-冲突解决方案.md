# MyBatis Plus 和 PageHelper 分页冲突解决方案

## 问题描述

MyBatis Plus 和 PageHelper 都通过 MyBatis 拦截器实现分页功能，当两者同时存在时会产生冲突，导致分页失效或异常。

## 解决方案

### 方案一：只使用 MyBatis Plus 分页（推荐）

**优点**：MyBatis Plus 功能更强大，与 MyBatis Plus 其他功能集成更好

**步骤**：
1. 移除 PageHelper 依赖
2. 配置 MyBatis Plus 分页插件

### 方案二：只使用 PageHelper 分页

**优点**：PageHelper 使用简单，支持多种数据库

**步骤**：
1. 移除 MyBatis Plus 分页插件配置
2. 保留 PageHelper 配置

### 方案三：两者共存（不推荐）

如果必须同时使用，需要配置拦截器优先级，但容易出现问题。

## 推荐方案：使用 MyBatis Plus 分页

### 1. 移除 PageHelper 依赖

在 `pom.xml` 中移除或注释掉 PageHelper 依赖：

```xml
<!-- 移除或注释掉 -->
<!--
<dependency>
    <groupId>com.github.pagehelper</groupId>
    <artifactId>pagehelper-spring-boot-starter</artifactId>
    <version>1.4.6</version>
</dependency>
-->
```

### 2. 配置 MyBatis Plus 分页插件

在配置类中添加分页插件：

```java
@Configuration
public class MybatisPlusConfig {
    
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 添加分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
```

### 3. 使用方式

```java
// 方式1：使用 IPage
IPage<User> page = new Page<>(1, 10); // 第1页，每页10条
IPage<User> result = userMapper.selectPage(page, null);

// 方式2：使用 Page 对象
Page<User> page = new Page<>(1, 10);
Page<User> result = userService.page(page);

// 获取分页信息
long total = result.getTotal();
List<User> records = result.getRecords();
```

## 如果必须使用 PageHelper

### 1. 移除 MyBatis Plus 分页插件

在配置类中移除或注释掉分页插件：

```java
@Configuration
public class MybatisPlusConfig {
    
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 注释掉分页插件
        // interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
```

### 2. 配置 PageHelper

在 `application.yml` 中配置：

```yaml
pagehelper:
  helper-dialect: mysql
  reasonable: true
  support-methods-arguments: true
  params: count=countSql
```

### 3. 使用方式

```java
// 在查询前调用
PageHelper.startPage(1, 10); // 第1页，每页10条
List<User> users = userMapper.selectList(null);
PageInfo<User> pageInfo = new PageInfo<>(users);
```

## 两者共存方案（不推荐）

如果确实需要两者共存，可以通过配置拦截器顺序来实现：

```java
@Configuration
public class MybatisPlusConfig {
    
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 不添加分页插件，或者添加但设置较低优先级
        return interceptor;
    }
    
    @Bean
    public PageInterceptor pageInterceptor() {
        return new PageInterceptor();
    }
}
```

然后在 `application.yml` 中配置：

```yaml
pagehelper:
  helper-dialect: mysql
  reasonable: true
  auto-runtime-dialect: true
```

**注意**：这种方式容易出现问题，建议只使用一种分页方式。

## 常见错误

1. **分页失效**：两个拦截器冲突导致分页不生效
2. **SQL 异常**：分页 SQL 被重复处理导致语法错误
3. **性能问题**：两个拦截器都执行导致性能下降

## 最佳实践

1. **新项目**：推荐使用 MyBatis Plus 分页，功能更强大
2. **老项目**：如果已经大量使用 PageHelper，可以继续使用，但不要同时配置 MyBatis Plus 分页
3. **迁移**：从 PageHelper 迁移到 MyBatis Plus 分页时，需要修改所有分页代码
