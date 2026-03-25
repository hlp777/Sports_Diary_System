package com.sds.userach.mapper;

import java.util.List;
import com.sds.userach.domain.UserAchievements;

/**
 * 用户成就记录Mapper接口
 * 
 * @author hlp
 * @date 2026-03-25
 */
public interface UserAchievementsMapper 
{
    /**
     * 查询用户成就记录
     * 
     * @param id 用户成就记录主键
     * @return 用户成就记录
     */
    public UserAchievements selectUserAchievementsById(String id);

    /**
     * 查询用户成就记录列表
     * 
     * @param userAchievements 用户成就记录
     * @return 用户成就记录集合
     */
    public List<UserAchievements> selectUserAchievementsList(UserAchievements userAchievements);

    /**
     * 新增用户成就记录
     * 
     * @param userAchievements 用户成就记录
     * @return 结果
     */
    public int insertUserAchievements(UserAchievements userAchievements);

    /**
     * 修改用户成就记录
     * 
     * @param userAchievements 用户成就记录
     * @return 结果
     */
    public int updateUserAchievements(UserAchievements userAchievements);

    /**
     * 删除用户成就记录
     * 
     * @param id 用户成就记录主键
     * @return 结果
     */
    public int deleteUserAchievementsById(String id);

    /**
     * 批量删除用户成就记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserAchievementsByIds(String[] ids);
}
