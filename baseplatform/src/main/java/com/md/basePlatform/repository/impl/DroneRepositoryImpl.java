package com.md.basePlatform.repository.impl;

import com.md.basePlatform.domain.entity.DroneInfo;
import com.md.basePlatform.mapper.DroneMapper;
import com.md.basePlatform.repository.DroneRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 基于 MyBatis 的无人机仓储实现。
 *
 * 数据访问层的实现类 → 专门和数据库打交道
 */
@Repository
public class DroneRepositoryImpl implements DroneRepository {

    private final DroneMapper droneMapper;

    public DroneRepositoryImpl(DroneMapper droneMapper) {
        this.droneMapper = droneMapper;
    }

    /**
     * 查询全部无人机。
     *
     * @return 无人机列表
     */
    @Override
    public List<DroneInfo> findAll() {
        return droneMapper.findAll();
    }

    /**
     * 按主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体
     */
    @Override
    public DroneInfo findById(Long id) {
        return droneMapper.findById(id);
    }

    /**
     * 按序列号查询无人机。
     *
     * @param sn 序列号
     * @return 无人机实体
     */
    @Override
    public DroneInfo findBySn(String sn) {
        return droneMapper.findBySn(sn);
    }

    /**
     * 持久化新增无人机。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    @Override
    public int insert(DroneInfo drone) {
        return droneMapper.insert(drone);
    }

    /**
     * 更新无人机。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    @Override
    public int update(DroneInfo drone) {
        return droneMapper.update(drone);
    }

    /**
     * 逻辑删除无人机。
     *
     * @param id 无人机主键
     * @return 受影响行数
     */
    @Override
    public int softDelete(Long id) {
        return droneMapper.softDelete(id);
    }
}
