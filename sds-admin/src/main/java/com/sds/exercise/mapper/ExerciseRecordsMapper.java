package com.sds.exercise.mapper;

import java.util.List;
import com.sds.exercise.domain.ExerciseRecords;

/**
 * 运动记录Mapper接口
 * 
 * @author hlp
 * @date 2026-03-24
 */
public interface ExerciseRecordsMapper 
{
    /**
     * 查询运动记录
     * 
     * @param id 运动记录主键
     * @return 运动记录
     */
    public ExerciseRecords selectExerciseRecordsById(String id);

    /**
     * 查询运动记录列表
     * 
     * @param exerciseRecords 运动记录
     * @return 运动记录集合
     */
    public List<ExerciseRecords> selectExerciseRecordsList(ExerciseRecords exerciseRecords);

    /**
     * 新增运动记录
     * 
     * @param exerciseRecords 运动记录
     * @return 结果
     */
    public int insertExerciseRecords(ExerciseRecords exerciseRecords);

    /**
     * 修改运动记录
     * 
     * @param exerciseRecords 运动记录
     * @return 结果
     */
    public int updateExerciseRecords(ExerciseRecords exerciseRecords);

    /**
     * 删除运动记录
     * 
     * @param id 运动记录主键
     * @return 结果
     */
    public int deleteExerciseRecordsById(String id);

    /**
     * 批量删除运动记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteExerciseRecordsByIds(String[] ids);
}
