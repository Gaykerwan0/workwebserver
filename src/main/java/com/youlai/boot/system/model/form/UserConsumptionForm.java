package com.youlai.boot.system.model.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户消费记录表单
 */
@Data
@Schema(description = "用户消费记录表单")
public class UserConsumptionForm {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "消费金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "消费金额不能为空")
    private BigDecimal consumeAmount;

    @Schema(description = "消费时间，默认当前时间")
    private LocalDateTime consumeTime;

    @Schema(description = "消费备注")
    private String description;
}
