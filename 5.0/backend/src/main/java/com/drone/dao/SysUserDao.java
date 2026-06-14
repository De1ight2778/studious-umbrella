// 声明当前接口所在的包名
package com.drone.dao;

// 导入系统用户实体
import com.drone.entity.SysUser;

// 系统用户数据访问接口（DAO 层抽象，与 MyBatis Mapper 解耦）
public interface SysUserDao {

    // 按用户名查询唯一用户，不存在返回 null
    SysUser findByUsername(String username);

    // 插入新用户，返回影响行数
    int insert(SysUser user);
}
