package com.sds.userach.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.sds.common.annotation.Excel;
import com.sds.common.core.domain.BaseEntity;

/**
 * 用户成就记录对象 user_achievements
 * 
 * @author hlp
 * @date 2026-03-25
 */
public class UserAchievements extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** OpenID */
    @Excel(name = "OpenID")
    private String openId;

    /** 成就id */
    @Excel(name = "成就id")
    private String aId;

    /** 达成日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "达成日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date achievedDate;

    /** 成就描述 */
    @Excel(name = "成就描述")
    private String description;

    /** 图标文件名 */
    @Excel(name = "图标文件名")
    private String icon;

    /** 成就名称 */
    @Excel(name = "成就名称")
    private String name;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setOpenId(String openId) 
    {
        this.openId = openId;
    }

    public String getOpenId() 
    {
        return openId;
    }

    public void setaId(String aId) 
    {
        this.aId = aId;
    }

    public String getaId() 
    {
        return aId;
    }

    public void setAchievedDate(Date achievedDate) 
    {
        this.achievedDate = achievedDate;
    }

    public Date getAchievedDate() 
    {
        return achievedDate;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setIcon(String icon) 
    {
        this.icon = icon;
    }

    public String getIcon() 
    {
        return icon;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("openId", getOpenId())
            .append("aId", getaId())
            .append("achievedDate", getAchievedDate())
            .append("description", getDescription())
            .append("icon", getIcon())
            .append("name", getName())
            .toString();
    }
}
