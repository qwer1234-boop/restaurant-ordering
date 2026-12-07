package com.restaurant.mapper;

import com.restaurant.entity.OwnerAccount;
import org.apache.ibatis.annotations.Param;

/**
 * 老板账号数据访问。
 */
public interface OwnerAccountMapper {

    OwnerAccount selectByUsername(@Param("username") String username);

    int countAccounts();

    int insert(OwnerAccount account);

    int updatePassword(@Param("id") Integer id,
                        @Param("passwordHash") String passwordHash);
}
