package com.md.basePlatform.repository;

import com.md.basePlatform.domain.entity.DroneInfo;
import java.util.List;

/**
 * 无人机仓储接口。
 * 这是一个「接口」，专门定义无人机数据操作的规矩
 */
public interface DroneRepository {

    /**
     * 查询全部无人机。
     *
     * @return 无人机列表
     */
    List<DroneInfo> findAll();

    /**
     * 按主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体
     */
    DroneInfo findById(Long id);

    /**
     * 按序列号查询无人机。
     *
     * @param sn 序列号
     * @return 无人机实体
     */
    DroneInfo findBySn(String sn);

    /**
     * 持久化新增无人机。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    int insert(DroneInfo drone);

    /**
     * 更新无人机。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    int update(DroneInfo drone);

    /**
     * 逻辑删除无人机。
     *
     * @param id 无人机主键
     * @return 受影响行数
     */
    int softDelete(Long id);
}
