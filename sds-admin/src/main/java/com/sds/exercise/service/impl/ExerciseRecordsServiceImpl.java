package com.sds.exercise.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sds.exercise.mapper.ExerciseRecordsMapper;
import com.sds.exercise.domain.ExerciseRecords;
import com.sds.exercise.service.IExerciseRecordsService;

/**
 * 运动记录Service业务层处理
 *
 * @author hlp
 * @date 2026-03-24
 */
@Service
public class ExerciseRecordsServiceImpl implements IExerciseRecordsService
{
    @Autowired
    private ExerciseRecordsMapper exerciseRecordsMapper;

    /**
     * 查询运动记录
     *
     * @param id 运动记录主键
     * @return 运动记录
     */
    @Override
    public ExerciseRecords selectExerciseRecordsById(String id)
    {
        return exerciseRecordsMapper.selectExerciseRecordsById(id);
    }

    /**
     * 查询运动记录列表
     *
     * @param exerciseRecords 运动记录
     * @return 运动记录
     */
    @Override
    public List<ExerciseRecords> selectExerciseRecordsList(ExerciseRecords exerciseRecords)
    {
        return exerciseRecordsMapper.selectExerciseRecordsList(exerciseRecords);
    }

    /**
     * 新增运动记录
     *
     * @param exerciseRecords 运动记录
     * @return 结果
     */
    @Override
    public int insertExerciseRecords(ExerciseRecords exerciseRecords)
    {
        UUID uuid = UUID.randomUUID();
        exerciseRecords.setId(uuid.toString().trim().replaceAll("-",""));
        return exerciseRecordsMapper.insertExerciseRecords(exerciseRecords);
    }

    /**
     * 修改运动记录
     *
     * @param exerciseRecords 运动记录
     * @return 结果
     */
    @Override
    public int updateExerciseRecords(ExerciseRecords exerciseRecords)
    {
        return exerciseRecordsMapper.updateExerciseRecords(exerciseRecords);
    }

    /**
     * 批量删除运动记录
     *
     * @param ids 需要删除的运动记录主键
     * @return 结果
     */
    @Override
    public int deleteExerciseRecordsByIds(String[] ids)
    {
        return exerciseRecordsMapper.deleteExerciseRecordsByIds(ids);
    }

    /**
     * 删除运动记录信息
     *
     * @param id 运动记录主键
     * @return 结果
     */
    @Override
    public int deleteExerciseRecordsById(String id)
    {
        return exerciseRecordsMapper.deleteExerciseRecordsById(id);
    }
}
