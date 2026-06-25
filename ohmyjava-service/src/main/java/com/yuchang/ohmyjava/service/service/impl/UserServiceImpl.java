package com.yuchang.ohmyjava.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuchang.ohmyjava.common.core.exception.BusinessException;
import com.yuchang.ohmyjava.model.entity.SysUser;
import com.yuchang.ohmyjava.model.enums.ResultCode;
import com.yuchang.ohmyjava.model.vo.SysUserVO;
import com.yuchang.ohmyjava.service.mapper.UserMapper;
import com.yuchang.ohmyjava.service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 *
 * @author yuchang
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, SysUser> implements UserService {

    @Override
    public SysUserVO getUserDetailById(Long id) {
        SysUser user = this.getById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND.getCode(),
                    ResultCode.USER_NOT_FOUND.getMsg());
        }
        SysUserVO vo = new SysUserVO();
        BeanUtils.copyProperties(user, vo);
        return vo;
    }
}
