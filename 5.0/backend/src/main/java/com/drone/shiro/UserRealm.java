// 声明当前类所在的包名
package com.drone.shiro;

// 导入系统用户 DAO
import com.drone.dao.SysUserDao;
// 导入系统用户实体
import com.drone.entity.SysUser;
// 导入 Shiro 认证相关类（令牌、异常、认证信息等）
import org.apache.shiro.authc.*;
// 导入授权信息接口
import org.apache.shiro.authz.AuthorizationInfo;
// 导入简单授权信息实现
import org.apache.shiro.authz.SimpleAuthorizationInfo;
// 导入 SHA-256 哈希工具
import org.apache.shiro.crypto.hash.Sha256Hash;
// 导入同时支持认证与授权的 Realm 基类
import org.apache.shiro.realm.AuthorizingRealm;
// 导入主体集合，用于获取当前登录用户标识
import org.apache.shiro.subject.PrincipalCollection;
// 导入字节源工具，包装盐值
import org.apache.shiro.util.ByteSource;
// 导入 @Resource 注入
import javax.annotation.Resource;

// 自定义 Realm：从数据库加载用户并完成登录认证
public class UserRealm extends AuthorizingRealm {

    // 注入用户数据访问对象
    @Resource
    // 用于按用户名查询用户记录
    private SysUserDao sysUserDao;

    // 授权回调：加载用户角色、权限（本项目暂未配置具体权限）
    @Override
    // principals 包含已认证用户的主身份信息
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        // 返回空的授权信息，表示不授予额外角色/权限字符串
        return new SimpleAuthorizationInfo();
    }

    // 认证回调：根据令牌中的用户名加载密码与盐供 Shiro 比对
    @Override
    // token 一般为 UsernamePasswordToken
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        // 将通用令牌转为用户名密码令牌
        UsernamePasswordToken upToken = (UsernamePasswordToken) token;
        // 按用户名从数据库查询用户
        SysUser user = sysUserDao.findByUsername(upToken.getUsername());
        // 用户不存在则抛出未知账户异常
        if (user == null) {
            throw new UnknownAccountException("用户不存在");
        }
        // status 为 0 表示账号已禁用
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new LockedAccountException("账号已禁用");
        }
        // 构造认证信息：主体名、密文密码、盐、Realm 名称
        return new SimpleAuthenticationInfo(
                user.getUsername(),
                user.getPassword(),
                ByteSource.Util.bytes(user.getSalt()),
                getName()
        );
    }

    // 静态工具方法：按与存储时相同规则计算密码哈希（注册或重置密码时使用）
    public static String encryptPassword(String username, String password, String salt) {
        // 使用密码、盐、1024 次迭代做 SHA-256，返回十六进制字符串
        return new Sha256Hash(password, salt, 1024).toHex();
    }
}
