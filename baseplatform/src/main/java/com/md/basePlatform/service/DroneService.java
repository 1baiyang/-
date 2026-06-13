package com.md.basePlatform.service;

import com.md.basePlatform.domain.dto.DroneCreateRequest;
import com.md.basePlatform.domain.dto.DroneUpdateRequest;
import com.md.basePlatform.domain.entity.DroneInfo;
import java.util.List;

/**
 * 无人机服务接口。
 */
public interface DroneService {

    /**
     * 查询全部无人机。
     *
     * @return 无人机列表
     */
    List<DroneInfo> listAll();

    /**
     * 按主键查询单个无人机。
     *
     * @param id 无人机主键
     * @return 无人机信息
     */
    DroneInfo getById(Long id);

    /**
     * 新增无人机。
     *
     * @param request 新增请求参数
     * @return 新增后的无人机信息
     */
    DroneInfo create(DroneCreateRequest request);

    /**
     * 更新无人机。
     *
     * @param id 无人机主键
     * @param request 更新请求参数
     * @return 更新后的无人机信息
     */
    DroneInfo update(Long id, DroneUpdateRequest request);

    /**
     * 删除无人机。
     *
     * @param id 无人机主键
     */
    void delete(Long id);

    /**
     * 重新生成 AI 规格说明。
     *
     * @param id 无人机主键
     * @return 更新后的无人机信息
     */
    DroneInfo regenerateAiSpec(Long id);
}
