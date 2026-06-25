package com.yuchang.ohmyjava.service.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuchang.ohmyjava.model.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口
 * <p>
 * 继承 BaseMapper 即可获得 CRUD 能力，无需编写 XML。
 * 复杂 SQL 可在 resources/mapper/ 下编写对应 XML 文件。
 * </p>
 *
 * @author yuchang
 */
@Mapper
public interface UserMapper extends BaseMapper<SysUser> {
}
