// 声明当前类所在的包名
package com.drone.dao.impl;

// 导入用户 DAO 接口
import com.drone.dao.SysUserDao;
// 导入用户实体
import com.drone.entity.SysUser;
// 导入 MyBatis Mapper 接口
import com.drone.mapper.SysUserMapper;
// 导入 @Repository，标记为持久层组件
import org.springframework.stereotype.Repository;

// 导入 @Resource
import javax.annotation.Resource;

// 注册为 Spring 仓库 Bean，实现 SysUserDao
@Repository
// 用户 DAO 实现：委托 SysUserMapper 执行 SQL
public class SysUserDaoImpl implements SysUserDao {

    // 注入 MyBatis Mapper
    @Resource
    // 实际执行 SQL 的接口
    private SysUserMapper sysUserMapper;

    // 按用户名查询
    @Override
    // 转发到 Mapper 的 selectByUsername
    public SysUser findByUsername(String username) {
        return sysUserMapper.selectByUsername(username);
    }

    // 插入用户
    @Override
    // 转发到 Mapper 的 insert
    public int insert(SysUser user) {
        return sysUserMapper.insert(user);
    }
}
