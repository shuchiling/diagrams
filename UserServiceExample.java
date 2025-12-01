package com.example.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务示例
 * 演示如何使用 MyBatis Plus 分页（推荐方案）
 */
@Service
public class UserServiceExample {

    @Autowired
    private UserMapper userMapper;

    /**
     * 方式1：使用 IPage 进行分页查询
     * 
     * @param current 当前页码，从1开始
     * @param size 每页数量
     * @return 分页结果
     */
    public IPage<User> getUserPage1(int current, int size) {
        // 创建分页对象，参数：当前页码，每页数量
        IPage<User> page = new Page<>(current, size);
        
        // 执行分页查询
        IPage<User> result = userMapper.selectPage(page, null);
        
        // 或者带条件查询
        // QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        // queryWrapper.eq("status", 1);
        // IPage<User> result = userMapper.selectPage(page, queryWrapper);
        
        return result;
    }

    /**
     * 方式2：使用 Page 对象（推荐）
     * 
     * @param current 当前页码
     * @param size 每页数量
     * @return 分页结果
     */
    public Page<User> getUserPage2(int current, int size) {
        Page<User> page = new Page<>(current, size);
        
        // 执行查询
        Page<User> result = userMapper.selectPage(page, null);
        
        // 获取分页信息
        long total = result.getTotal();        // 总记录数
        List<User> records = result.getRecords(); // 当前页数据
        long pages = result.getPages();        // 总页数
        long currentPage = result.getCurrent(); // 当前页码
        long pageSize = result.getSize();      // 每页数量
        
        return result;
    }

    /**
     * 方式3：自定义分页查询（使用 XML 或注解）
     * 
     * @param current 当前页码
     * @param size 每页数量
     * @return 分页结果
     */
    public IPage<User> getUserPageWithCustomQuery(int current, int size) {
        IPage<User> page = new Page<>(current, size);
        
        // 假设在 Mapper 中有自定义方法
        // IPage<User> result = userMapper.selectUserWithRole(page);
        
        return page;
    }

    /**
     * 方式4：不进行 count 查询（性能优化）
     * 当不需要总记录数时，可以关闭 count 查询
     * 
     * @param current 当前页码
     * @param size 每页数量
     * @return 分页结果
     */
    public IPage<User> getUserPageWithoutCount(int current, int size) {
        Page<User> page = new Page<>(current, size);
        // 关闭 count 查询
        page.setSearchCount(false);
        
        IPage<User> result = userMapper.selectPage(page, null);
        return result;
    }
}
