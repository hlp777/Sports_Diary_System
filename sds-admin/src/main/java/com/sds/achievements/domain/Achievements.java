package com.sds.achievements.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.sds.common.annotation.Excel;
import com.sds.common.core.domain.BaseEntity;

/**
 * 成就信息对象 achievements
 * 
 * @author hlp
 * @date 2026-03-24
 */
public class Achievements extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** 编号 */
    @Excel(name = "编号")
    private String aId;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    /** 图标名 */
    @Excel(name = "图标名")
    private String icon;

    /** 排序 */
    @Excel(name = "排序")
    private Long order;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setaId(String aId) 
    {
        this.aId = aId;
    }

    public String getaId() 
    {
        return aId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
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

    public void setOrder(Long order) 
    {
        this.order = order;
    }

    public Long getOrder() 
    {
        return order;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("aId", getaId())
            .append("name", getName())
            .append("description", getDescription())
            .append("icon", getIcon())
            .append("order", getOrder())
            .toString();
    }
}
