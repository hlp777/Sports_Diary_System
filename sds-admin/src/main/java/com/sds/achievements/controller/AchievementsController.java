package com.sds.achievements.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.sds.achievements.domain.Achievements;
import com.sds.achievements.service.IAchievementsService;
import com.sds.common.utils.poi.ExcelUtil;
import com.sds.common.core.page.TableDataInfo;

/**
 * 成就信息Controller
 * 
 * @author hlp
 * @date 2026-03-24
 */
@RestController
@RequestMapping("/achievements/achievements")
public class AchievementsController extends BaseController
{
    @Autowired
    private IAchievementsService achievementsService;

    /**
     * 查询成就信息列表
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:list')")
    @GetMapping("/list")
    public TableDataInfo list(Achievements achievements)
    {
        startPage();
        List<Achievements> list = achievementsService.selectAchievementsList(achievements);
        return getDataTable(list);
    }

    /**
     * 导出成就信息列表
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:export')")
    @Log(title = "成就信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Achievements achievements)
    {
        List<Achievements> list = achievementsService.selectAchievementsList(achievements);
        ExcelUtil<Achievements> util = new ExcelUtil<Achievements>(Achievements.class);
        util.exportExcel(response, list, "成就信息数据");
    }

    /**
     * 获取成就信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(achievementsService.selectAchievementsById(id));
    }

    /**
     * 新增成就信息
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:add')")
    @Log(title = "成就信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Achievements achievements)
    {
        return toAjax(achievementsService.insertAchievements(achievements));
    }

    /**
     * 修改成就信息
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:edit')")
    @Log(title = "成就信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Achievements achievements)
    {
        return toAjax(achievementsService.updateAchievements(achievements));
    }

    /**
     * 删除成就信息
     */
    @PreAuthorize("@ss.hasPermi('achievements:achievements:remove')")
    @Log(title = "成就信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(achievementsService.deleteAchievementsByIds(ids));
    }
}
