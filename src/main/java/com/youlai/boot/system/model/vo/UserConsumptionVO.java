package com.youlai.boot.system.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户消费记录视图
 */
@Data
@Schema(description = "用户消费记录视图对象")
public class UserConsumptionVO {

    @Schema(description = "记录ID")
    private Long id;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "消费金额")
    private BigDecimal consumeAmount;

    @Schema(description = "消费时间")
    @JsonFormat(pattern = "yyyy/MM/dd HH:mm")
    private LocalDateTime consumeTime;

    @Schema(description = "消费备注")
    private String description;

    @Schema(description = "消费后余额")
    private BigDecimal balanceAfter;
}
