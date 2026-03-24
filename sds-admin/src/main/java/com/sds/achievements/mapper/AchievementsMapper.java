package com.sds.achievements.mapper;

import java.util.List;
import com.sds.achievements.domain.Achievements;

/**
 * 成就信息Mapper接口
 * 
 * @author hlp
 * @date 2026-03-24
 */
public interface AchievementsMapper 
{
    /**
     * 查询成就信息
     * 
     * @param id 成就信息主键
     * @return 成就信息
     */
    public Achievements selectAchievementsById(String id);

    /**
     * 查询成就信息列表
     * 
     * @param achievements 成就信息
     * @return 成就信息集合
     */
    public List<Achievements> selectAchievementsList(Achievements achievements);

    /**
     * 新增成就信息
     * 
     * @param achievements 成就信息
     * @return 结果
     */
    public int insertAchievements(Achievements achievements);

    /**
     * 修改成就信息
     * 
     * @param achievements 成就信息
     * @return 结果
     */
    public int updateAchievements(Achievements achievements);

    /**
     * 删除成就信息
     * 
     * @param id 成就信息主键
     * @return 结果
     */
    public int deleteAchievementsById(String id);

    /**
     * 批量删除成就信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAchievementsByIds(String[] ids);
}
