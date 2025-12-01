# MyBatis Plus 和 PageHelper 分页冲突解决方案

## 问题说明

MyBatis Plus 和 PageHelper 都通过 MyBatis 拦截器实现分页功能，当两者同时存在时会产生冲突，导致：
- 分页失效
- SQL 语法错误
- 性能问题

## 快速解决方案

### ✅ 推荐方案：只使用 MyBatis Plus 分页

1. **移除 PageHelper 依赖**
   - 在 `pom.xml` 中注释或删除 PageHelper 依赖

2. **配置 MyBatis Plus 分页插件**
   - 参考 `MybatisPlusConfig.java` 文件
   - 根据数据库类型配置 `DbType`

3. **使用方式**
   ```java
   // 创建分页对象
   IPage<User> page = new Page<>(1, 10); // 第1页，每页10条
   
   // 执行分页查询
   IPage<User> result = userMapper.selectPage(page, null);
   
   // 获取结果
   long total = result.getTotal();
   List<User> records = result.getRecords();
   ```

### 备选方案：只使用 PageHelper

1. **注释掉 MyBatis Plus 分页插件**
   - 在 `MybatisPlusConfig.java` 中注释掉 `PaginationInnerInterceptor`

2. **配置 PageHelper**
   - 在 `application.yml` 中配置 PageHelper 参数

3. **使用方式**
   ```java
   // 设置分页参数
   PageHelper.startPage(1, 10);
   
   // 执行查询
   List<User> users = userMapper.selectList(null);
   
   // 获取分页信息
   PageInfo<User> pageInfo = new PageInfo<>(users);
   ```

## 文件说明

- `MybatisPlusConfig.java` - MyBatis Plus 配置类（包含分页插件配置）
- `UserServiceExample.java` - MyBatis Plus 分页使用示例
- `PageHelperExample.java` - PageHelper 使用示例
- `application.yml.example` - 配置文件示例
- `pom.xml.example` - Maven 依赖配置示例
- `MyBatisPlus-PageHelper-冲突解决方案.md` - 详细解决方案文档

## 注意事项

⚠️ **重要**：不要同时配置两种分页方式！

- 如果使用 MyBatis Plus 分页：移除 PageHelper 依赖，使用 `MybatisPlusConfig` 中的配置
- 如果使用 PageHelper：注释掉 `MybatisPlusConfig` 中的分页插件，配置 PageHelper

## 常见问题

**Q: 为什么会出现冲突？**  
A: 两个插件都通过 MyBatis 拦截器实现分页，会同时处理 SQL，导致 SQL 被重复处理。

**Q: 如何选择使用哪个？**  
A: 
- 新项目推荐使用 MyBatis Plus 分页（功能更强大，与 MyBatis Plus 集成更好）
- 老项目如果已经大量使用 PageHelper，可以继续使用

**Q: 可以两者共存吗？**  
A: 不推荐。虽然可以通过配置拦截器优先级实现，但容易出现问题，建议只使用一种。

## 参考文档

- [MyBatis Plus 分页插件文档](https://baomidou.com/pages/97710a/)
- [PageHelper 官方文档](https://github.com/pagehelper/Mybatis-PageHelper)
