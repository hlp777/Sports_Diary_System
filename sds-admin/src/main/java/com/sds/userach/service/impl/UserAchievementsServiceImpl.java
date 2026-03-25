package com.sds.userach.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sds.userach.mapper.UserAchievementsMapper;
import com.sds.userach.domain.UserAchievements;
import com.sds.userach.service.IUserAchievementsService;

/**
 * 用户成就记录Service业务层处理
 *
 * @author hlp
 * @date 2026-03-25
 */
@Service
public class UserAchievementsServiceImpl implements IUserAchievementsService
{
    @Autowired
    private UserAchievementsMapper userAchievementsMapper;

    /**
     * 查询用户成就记录
     *
     * @param id 用户成就记录主键
     * @return 用户成就记录
     */
    @Override
    public UserAchievements selectUserAchievementsById(String id)
    {
        return userAchievementsMapper.selectUserAchievementsById(id);
    }

    /**
     * 查询用户成就记录列表
     *
     * @param userAchievements 用户成就记录
     * @return 用户成就记录
     */
    @Override
    public List<UserAchievements> selectUserAchievementsList(UserAchievements userAchievements)
    {
        return userAchievementsMapper.selectUserAchievementsList(userAchievements);
    }

    /**
     * 新增用户成就记录
     *
     * @param userAchievements 用户成就记录
     * @return 结果
     */
    @Override
    public int insertUserAchievements(UserAchievements userAchievements)
    {
        UUID uuid = UUID.randomUUID();
        userAchievements.setId(uuid.toString().trim().replaceAll("-",""));
        return userAchievementsMapper.insertUserAchievements(userAchievements);
    }

    /**
     * 修改用户成就记录
     *
     * @param userAchievements 用户成就记录
     * @return 结果
     */
    @Override
    public int updateUserAchievements(UserAchievements userAchievements)
    {
        return userAchievementsMapper.updateUserAchievements(userAchievements);
    }

    /**
     * 批量删除用户成就记录
     *
     * @param ids 需要删除的用户成就记录主键
     * @return 结果
     */
    @Override
    public int deleteUserAchievementsByIds(String[] ids)
    {
        return userAchievementsMapper.deleteUserAchievementsByIds(ids);
    }

    /**
     * 删除用户成就记录信息
     *
     * @param id 用户成就记录主键
     * @return 结果
     */
    @Override
    public int deleteUserAchievementsById(String id)
    {
        return userAchievementsMapper.deleteUserAchievementsById(id);
    }
}
