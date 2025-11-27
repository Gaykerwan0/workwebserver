package com.youlai.boot.system.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户消费记录
 */
@Data
@TableName("sys_user_consumption")
public class UserConsumption {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 消费金额
     */
    private BigDecimal consumeAmount;

    /**
     * 消费时间
     */
    private LocalDateTime consumeTime;

    /**
     * 消费备注
     */
    private String description;

    /**
     * 消费后的余额
     */
    private BigDecimal balanceAfter;
}
