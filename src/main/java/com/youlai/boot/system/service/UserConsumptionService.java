package com.youlai.boot.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.youlai.boot.system.model.entity.UserConsumption;
import com.youlai.boot.system.model.form.UserConsumptionForm;
import com.youlai.boot.system.model.query.UserConsumptionPageQuery;
import com.youlai.boot.system.model.vo.UserConsumptionVO;

public interface UserConsumptionService extends IService<UserConsumption> {

    IPage<UserConsumptionVO> getUserConsumptionPage(UserConsumptionPageQuery queryParams);

    boolean saveConsumption(UserConsumptionForm formData);
}
