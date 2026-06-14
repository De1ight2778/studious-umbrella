// 声明当前接口所在的包名
package com.drone.mapper;

// 导入系统用户实体
import com.drone.entity.SysUser;
// 导入 MyBatis 的 @Mapper，由 MyBatis 生成代理实现
import org.apache.ibatis.annotations.Mapper;
// 导入 @Param，为 XML 中 #{username} 等绑定参数名
import org.apache.ibatis.annotations.Param;

// MyBatis Mapper：系统用户表 SQL 映射接口（具体 SQL 在 XML 中）
@Mapper
// 定义用户表访问方法
public interface SysUserMapper {

    // 按用户名查询单条记录，SQL 见 SysUserMapper.xml
    SysUser selectByUsername(@Param("username") String username);

    // 插入用户记录，返回影响行数
    int insert(SysUser user);
}
