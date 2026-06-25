package com.yuchang.ohmyjava.service.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuchang.ohmyjava.model.entity.SysUser;
import com.yuchang.ohmyjava.model.vo.SysUserVO;

/**
 * 用户服务接口
 * <p>
 * 继承 IService 获得通用 CRUD 方法，再定义业务方法。
 * </p>
 *
 * @author yuchang
 */
public interface UserService extends IService<SysUser> {

    /**
     * 根据 ID 查询用户详情（VO）
     *
     * @param id 用户ID
     * @return 用户VO
     */
    SysUserVO getUserDetailById(Long id);
}
