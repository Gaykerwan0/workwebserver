package com.youlai.boot.system.model.query;

import com.youlai.boot.common.base.BasePageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户消费记录分页查询
 */
@Data
@Schema(description = "用户消费记录分页查询参数")
public class UserConsumptionPageQuery extends BasePageQuery {

    @Schema(description = "用户ID")
    private Long userId;
}
