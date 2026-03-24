package com.sds.achievements.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sds.achievements.mapper.AchievementsMapper;
import com.sds.achievements.domain.Achievements;
import com.sds.achievements.service.IAchievementsService;

/**
 * 成就信息Service业务层处理
 *
 * @author hlp
 * @date 2026-03-24
 */
@Service
public class AchievementsServiceImpl implements IAchievementsService
{
    @Autowired
    private AchievementsMapper achievementsMapper;

    /**
     * 查询成就信息
     *
     * @param id 成就信息主键
     * @return 成就信息
     */
    @Override
    public Achievements selectAchievementsById(String id)
    {
        return achievementsMapper.selectAchievementsById(id);
    }

    /**
     * 查询成就信息列表
     *
     * @param achievements 成就信息
     * @return 成就信息
     */
    @Override
    public List<Achievements> selectAchievementsList(Achievements achievements)
    {
        return achievementsMapper.selectAchievementsList(achievements);
    }

    /**
     * 新增成就信息
     *
     * @param achievements 成就信息
     * @return 结果
     */
    @Override
    public int insertAchievements(Achievements achievements)
    {
        UUID uuid = UUID.randomUUID();
        achievements.setId(uuid.toString().trim().replaceAll("-",""));
        return achievementsMapper.insertAchievements(achievements);
    }

    /**
     * 修改成就信息
     *
     * @param achievements 成就信息
     * @return 结果
     */
    @Override
    public int updateAchievements(Achievements achievements)
    {
        return achievementsMapper.updateAchievements(achievements);
    }

    /**
     * 批量删除成就信息
     *
     * @param ids 需要删除的成就信息主键
     * @return 结果
     */
    @Override
    public int deleteAchievementsByIds(String[] ids)
    {
        return achievementsMapper.deleteAchievementsByIds(ids);
    }

    /**
     * 删除成就信息信息
     *
     * @param id 成就信息主键
     * @return 结果
     */
    @Override
    public int deleteAchievementsById(String id)
    {
        return achievementsMapper.deleteAchievementsById(id);
    }
}
