package com.youlai.boot.system.service.impl;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.youlai.boot.system.mapper.UserConsumptionMapper;
import com.youlai.boot.system.model.entity.User;
import com.youlai.boot.system.model.entity.UserConsumption;
import com.youlai.boot.system.model.form.UserConsumptionForm;
import com.youlai.boot.system.model.query.UserConsumptionPageQuery;
import com.youlai.boot.system.model.vo.UserConsumptionVO;
import com.youlai.boot.system.service.UserConsumptionService;
import com.youlai.boot.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserConsumptionServiceImpl extends ServiceImpl<UserConsumptionMapper, UserConsumption> implements UserConsumptionService {

    private final UserService userService;

    @Override
    public IPage<UserConsumptionVO> getUserConsumptionPage(UserConsumptionPageQuery queryParams) {
        Page<UserConsumptionVO> page = new Page<>(queryParams.getPageNum(), queryParams.getPageSize());
        return this.baseMapper.getUserConsumptionPage(page, queryParams);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveConsumption(UserConsumptionForm formData) {
        User user = userService.getById(formData.getUserId());
        Assert.notNull(user, "用户不存在");

        BigDecimal consumeAmount = formData.getConsumeAmount();
        LocalDateTime consumeTime = formData.getConsumeTime() == null ? LocalDateTime.now() : formData.getConsumeTime();

        BigDecimal currentBalance = user.getBalance() == null ? BigDecimal.ZERO : user.getBalance();
        BigDecimal balanceAfter = currentBalance.subtract(consumeAmount);

        UserConsumption consumption = new UserConsumption();
        consumption.setUserId(user.getId());
        consumption.setConsumeAmount(consumeAmount);
        consumption.setConsumeTime(consumeTime);
        consumption.setDescription(formData.getDescription());
        consumption.setBalanceAfter(balanceAfter);

        boolean saved = this.save(consumption);

        boolean updated = userService.updateById(buildUpdatedUser(user, balanceAfter, consumeTime, consumeAmount));

        return saved && updated;
    }

    private User buildUpdatedUser(User user, BigDecimal balanceAfter, LocalDateTime consumeTime, BigDecimal consumeAmount) {
        User updatedUser = new User();
        updatedUser.setId(user.getId());
        updatedUser.setBalance(balanceAfter);
        updatedUser.setLastConsumptionTime(consumeTime);
        updatedUser.setLastConsumptionAmount(consumeAmount);
        return updatedUser;
    }
}
