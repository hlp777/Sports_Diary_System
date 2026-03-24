package com.sds.exercise.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.sds.common.annotation.Excel;
import com.sds.common.core.domain.BaseEntity;

/**
 * 运动记录对象 exercise_records
 * 
 * @author hlp
 * @date 2026-03-24
 */
public class ExerciseRecords extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** openId */
    @Excel(name = "openId")
    private String openId;

    /** 运动类型 */
    @Excel(name = "运动类型")
    private String sportType;

    /** 运动时长（分钟） */
    @Excel(name = "运动时长", readConverterExp = "分=钟")
    private String duration;

    /** 消耗热量（千卡） */
    @Excel(name = "消耗热量", readConverterExp = "千=卡")
    private String calories;

    /** 代谢当量（MET） */
    @Excel(name = "代谢当量", readConverterExp = "M=ET")
    private BigDecimal metValue;

    /** 体重（公斤） */
    @Excel(name = "体重", readConverterExp = "公=斤")
    private BigDecimal weight;

    /** 运动日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "运动日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date date;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /** 运动感受 */
    @Excel(name = "运动感受")
    private String feeling;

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

    public void setSportType(String sportType) 
    {
        this.sportType = sportType;
    }

    public String getSportType() 
    {
        return sportType;
    }

    public void setDuration(String duration) 
    {
        this.duration = duration;
    }

    public String getDuration() 
    {
        return duration;
    }

    public void setCalories(String calories) 
    {
        this.calories = calories;
    }

    public String getCalories() 
    {
        return calories;
    }

    public void setMetValue(BigDecimal metValue) 
    {
        this.metValue = metValue;
    }

    public BigDecimal getMetValue() 
    {
        return metValue;
    }

    public void setWeight(BigDecimal weight) 
    {
        this.weight = weight;
    }

    public BigDecimal getWeight() 
    {
        return weight;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public Date getDate() 
    {
        return date;
    }

    public void setCreatedTime(Date createdTime) 
    {
        this.createdTime = createdTime;
    }

    public Date getCreatedTime() 
    {
        return createdTime;
    }

    public void setFeeling(String feeling) 
    {
        this.feeling = feeling;
    }

    public String getFeeling() 
    {
        return feeling;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("openId", getOpenId())
            .append("sportType", getSportType())
            .append("duration", getDuration())
            .append("calories", getCalories())
            .append("metValue", getMetValue())
            .append("weight", getWeight())
            .append("date", getDate())
            .append("createdTime", getCreatedTime())
            .append("feeling", getFeeling())
            .toString();
    }
}
