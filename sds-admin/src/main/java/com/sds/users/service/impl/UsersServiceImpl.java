package com.sds.users.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sds.users.mapper.UsersMapper;
import com.sds.users.domain.Users;
import com.sds.users.service.IUsersService;

/**
 * 用户信息Service业务层处理
 *
 * @author hlp
 * @date 2026-03-23
 */
@Service
public class UsersServiceImpl implements IUsersService
{
    @Autowired
    private UsersMapper usersMapper;

    /**
     * 查询用户信息
     *
     * @param id 用户信息主键
     * @return 用户信息
     */
    @Override
    public Users selectUsersById(String id)
    {
        return usersMapper.selectUsersById(id);
    }

    /**
     * 查询用户信息列表
     *
     * @param users 用户信息
     * @return 用户信息
     */
    @Override
    public List<Users> selectUsersList(Users users)
    {
        return usersMapper.selectUsersList(users);
    }

    /**
     * 新增用户信息
     *
     * @param users 用户信息
     * @return 结果
     */
    @Override
    public int insertUsers(Users users)
    {
        String openId = users.getOpenId();
        int count = usersMapper.selectUsersByopenId(openId);
        if(!(count > 0)){
            UUID uuid = UUID.randomUUID();
            users.setId(uuid.toString().trim().replaceAll("-",""));
            return usersMapper.insertUsers(users);
        }
        return 1;
    }

    /**
     * 修改用户信息
     *
     * @param users 用户信息
     * @return 结果
     */
    @Override
    public int updateUsers(Users users)
    {
        return usersMapper.updateUsers(users);
    }

    /**
     * 批量删除用户信息
     *
     * @param ids 需要删除的用户信息主键
     * @return 结果
     */
    @Override
    public int deleteUsersByIds(String[] ids)
    {
        return usersMapper.deleteUsersByIds(ids);
    }

    /**
     * 删除用户信息信息
     *
     * @param id 用户信息主键
     * @return 结果
     */
    @Override
    public int deleteUsersById(String id)
    {
        return usersMapper.deleteUsersById(id);
    }
}
