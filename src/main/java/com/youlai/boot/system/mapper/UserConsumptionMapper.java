package com.youlai.boot.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.youlai.boot.system.model.entity.UserConsumption;
import com.youlai.boot.system.model.query.UserConsumptionPageQuery;
import com.youlai.boot.system.model.vo.UserConsumptionVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserConsumptionMapper extends BaseMapper<UserConsumption> {

    Page<UserConsumptionVO> getUserConsumptionPage(Page<UserConsumptionVO> page,
                                                   @Param("query") UserConsumptionPageQuery queryParams);
}
