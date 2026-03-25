package com.sds.userach.controller;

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
import com.sds.userach.domain.UserAchievements;
import com.sds.userach.service.IUserAchievementsService;
import com.sds.common.utils.poi.ExcelUtil;
import com.sds.common.core.page.TableDataInfo;

/**
 * 用户成就记录Controller
 * 
 * @author hlp
 * @date 2026-03-25
 */
@RestController
@RequestMapping("/userach/userach")
public class UserAchievementsController extends BaseController
{
    @Autowired
    private IUserAchievementsService userAchievementsService;

    /**
     * 查询用户成就记录列表
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserAchievements userAchievements)
    {
        startPage();
        List<UserAchievements> list = userAchievementsService.selectUserAchievementsList(userAchievements);
        return getDataTable(list);
    }

    /**
     * 导出用户成就记录列表
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:export')")
    @Log(title = "用户成就记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserAchievements userAchievements)
    {
        List<UserAchievements> list = userAchievementsService.selectUserAchievementsList(userAchievements);
        ExcelUtil<UserAchievements> util = new ExcelUtil<UserAchievements>(UserAchievements.class);
        util.exportExcel(response, list, "用户成就记录数据");
    }

    /**
     * 获取用户成就记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(userAchievementsService.selectUserAchievementsById(id));
    }

    /**
     * 新增用户成就记录
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:add')")
    @Log(title = "用户成就记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserAchievements userAchievements)
    {
        return toAjax(userAchievementsService.insertUserAchievements(userAchievements));
    }

    /**
     * 修改用户成就记录
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:edit')")
    @Log(title = "用户成就记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserAchievements userAchievements)
    {
        return toAjax(userAchievementsService.updateUserAchievements(userAchievements));
    }

    /**
     * 删除用户成就记录
     */
    @PreAuthorize("@ss.hasPermi('userach:userach:remove')")
    @Log(title = "用户成就记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(userAchievementsService.deleteUserAchievementsByIds(ids));
    }
}
