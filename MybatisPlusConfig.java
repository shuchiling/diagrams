package com.example.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis Plus 配置类
 * 
 * 解决 MyBatis Plus 和 PageHelper 分页冲突的方案：
 * 
 * 方案一（推荐）：只使用 MyBatis Plus 分页
 * - 移除 PageHelper 依赖
 * - 使用此配置类中的分页插件
 * 
 * 方案二：只使用 PageHelper
 * - 注释掉下面的分页插件配置
 * - 在 application.yml 中配置 PageHelper
 * 
 * 方案三：两者共存（不推荐）
 * - 注释掉分页插件，使用 PageHelper
 * - 或者配置拦截器优先级
 */
@Configuration
public class MybatisPlusConfig {

    /**
     * MyBatis Plus 拦截器配置
     * 
     * 如果使用 MyBatis Plus 分页，保留此配置
     * 如果使用 PageHelper，注释掉 PaginationInnerInterceptor 部分
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        
        // MyBatis Plus 分页插件
        // 根据你的数据库类型选择：MYSQL, ORACLE, POSTGRE_SQL, SQL_SERVER 等
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        
        // 设置单页分页条数限制，默认无限制
        paginationInnerInterceptor.setMaxLimit(500L);
        
        // 设置溢出总页数后进行处理（默认不处理）
        paginationInnerInterceptor.setOverflow(false);
        
        // 开启 count 的 join 优化,只针对部分 left join
        paginationInnerInterceptor.setOptimizeJoinOfCountSql(true);
        
        interceptor.addInnerInterceptor(paginationInnerInterceptor);
        
        return interceptor;
    }
}
