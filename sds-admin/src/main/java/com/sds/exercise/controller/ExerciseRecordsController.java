package com.sds.exercise.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.sds.common.annotation.Anonymous;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sds.common.annotation.Log;
import com.sds.common.core.controller.BaseController;
import com.sds.common.core.domain.AjaxResult;
import com.sds.common.enums.BusinessType;
import com.sds.exercise.domain.ExerciseRecords;
import com.sds.exercise.service.IExerciseRecordsService;
import com.sds.common.utils.poi.ExcelUtil;
import com.sds.common.core.page.TableDataInfo;

/**
 * 运动记录Controller
 *
 * @author hlp
 * @date 2026-03-24
 */
@RestController
@RequestMapping("/exercise/exercise")
public class ExerciseRecordsController extends BaseController
{
    @Autowired
    private IExerciseRecordsService exerciseRecordsService;

    /**
     * 查询运动记录列表
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:list')")
    @GetMapping("/list")
    public TableDataInfo list(ExerciseRecords exerciseRecords)
    {
        startPage();
        List<ExerciseRecords> list = exerciseRecordsService.selectExerciseRecordsList(exerciseRecords);
        return getDataTable(list);
    }

    /**
     * 导出运动记录列表
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:export')")
    @Log(title = "运动记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ExerciseRecords exerciseRecords)
    {
        List<ExerciseRecords> list = exerciseRecordsService.selectExerciseRecordsList(exerciseRecords);
        ExcelUtil<ExerciseRecords> util = new ExcelUtil<ExerciseRecords>(ExerciseRecords.class);
        util.exportExcel(response, list, "运动记录数据");
    }

    /**
     * 获取运动记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(exerciseRecordsService.selectExerciseRecordsById(id));
    }

    /**
     * 新增运动记录
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:add')")
    @Log(title = "运动记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ExerciseRecords exerciseRecords)
    {
        return toAjax(exerciseRecordsService.insertExerciseRecords(exerciseRecords));
    }

    /**
     * 新增运动记录wx
     */
    @Anonymous
    @Log(title = "运动记录", businessType = BusinessType.INSERT)
    @PostMapping("/addExercise")
    public AjaxResult addExercise(@RequestBody ExerciseRecords exerciseRecords)
    {
        return toAjax(exerciseRecordsService.insertExerciseRecords(exerciseRecords));
    }

    /**
     * 修改运动记录
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:edit')")
    @Log(title = "运动记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ExerciseRecords exerciseRecords)
    {
        return toAjax(exerciseRecordsService.updateExerciseRecords(exerciseRecords));
    }

    /**
     * 删除运动记录
     */
    @PreAuthorize("@ss.hasPermi('exercise:exercise:remove')")
    @Log(title = "运动记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(exerciseRecordsService.deleteExerciseRecordsByIds(ids));
    }
}
