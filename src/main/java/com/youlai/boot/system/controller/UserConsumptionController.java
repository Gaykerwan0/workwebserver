package com.youlai.boot.system.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.youlai.boot.common.enums.LogModuleEnum;
import com.youlai.boot.common.annotation.Log;
import com.youlai.boot.core.web.PageResult;
import com.youlai.boot.core.web.Result;
import com.youlai.boot.system.model.form.UserConsumptionForm;
import com.youlai.boot.system.model.query.UserConsumptionPageQuery;
import com.youlai.boot.system.model.vo.UserConsumptionVO;
import com.youlai.boot.system.service.UserConsumptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 用户消费记录接口
 */
@Tag(name = "用户消费记录接口")
@RestController
@RequestMapping("/api/v1/user-consumptions")
@RequiredArgsConstructor
public class UserConsumptionController {

    private final UserConsumptionService userConsumptionService;

    @Operation(summary = "用户消费记录分页列表")
    @GetMapping("/page")
    @PreAuthorize("@ss.hasPerm('sys:user:query')")
    @Log(value = "用户消费记录分页列表", module = LogModuleEnum.USER)
    public PageResult<UserConsumptionVO> getUserConsumptionPage(@Valid UserConsumptionPageQuery queryParams) {
        IPage<UserConsumptionVO> result = userConsumptionService.getUserConsumptionPage(queryParams);
        return PageResult.success(result);
    }

    @Operation(summary = "新增用户消费记录")
    @PostMapping
    @PreAuthorize("@ss.hasPerm('sys:user:edit')")
    @Log(value = "新增用户消费记录", module = LogModuleEnum.USER)
    public Result<Void> saveUserConsumption(@RequestBody @Valid UserConsumptionForm formData) {
        boolean result = userConsumptionService.saveConsumption(formData);
        return Result.judge(result);
    }
}
