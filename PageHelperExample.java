package com.example.service;

import com.example.entity.User;
import com.example.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * PageHelper 使用示例
 * 
 * 注意：如果使用 PageHelper，需要：
 * 1. 在 MybatisPlusConfig 中注释掉分页插件
 * 2. 在 application.yml 中配置 PageHelper
 * 3. 不要同时使用 MyBatis Plus 分页
 */
@Service
public class PageHelperExample {

    @Autowired
    private UserMapper userMapper;

    /**
     * PageHelper 基本使用方式
     * 
     * @param pageNum 页码，从1开始
     * @param pageSize 每页数量
     * @return 分页信息
     */
    public PageInfo<User> getUserPageWithPageHelper(int pageNum, int pageSize) {
        // 在查询前调用，设置分页参数
        PageHelper.startPage(pageNum, pageSize);
        
        // 执行查询（会自动进行分页）
        List<User> users = userMapper.selectList(null);
        
        // 用 PageInfo 包装查询结果
        PageInfo<User> pageInfo = new PageInfo<>(users);
        
        // 获取分页信息
        long total = pageInfo.getTotal();           // 总记录数
        List<User> list = pageInfo.getList();      // 当前页数据
        int pages = pageInfo.getPages();            // 总页数
        int pageNum2 = pageInfo.getPageNum();       // 当前页码
        int pageSize2 = pageInfo.getPageSize();     // 每页数量
        
        return pageInfo;
    }

    /**
     * PageHelper 带排序
     * 
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 分页信息
     */
    public PageInfo<User> getUserPageWithOrder(int pageNum, int pageSize) {
        // 设置分页参数和排序
        PageHelper.startPage(pageNum, pageSize, "id DESC");
        
        List<User> users = userMapper.selectList(null);
        PageInfo<User> pageInfo = new PageInfo<>(users);
        
        return pageInfo;
    }

    /**
     * PageHelper 使用 PageInfo 的构造函数
     * 
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 分页信息
     */
    public PageInfo<User> getUserPageWithPageInfo(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> users = userMapper.selectList(null);
        
        // 使用 PageInfo 构造函数，可以设置导航页数
        PageInfo<User> pageInfo = new PageInfo<>(users, 5); // 5表示导航页数
        
        return pageInfo;
    }
}
