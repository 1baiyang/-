package com.md.basePlatform.mapper;

import com.md.basePlatform.domain.entity.DroneInfo;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 无人机 MyBatis 映射接口。
 */
public interface DroneMapper {

    /**
     * 查询全部有效无人机。
     *
     * @return 无人机列表
     */
    List<DroneInfo> findAll();

    /**
     * 按主键查询单个无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体
     */
    DroneInfo findById(@Param("id") Long id);

    /**
     * 按序列号查询单个无人机。
     *
     * @param sn 序列号
     * @return 无人机实体
     */
    DroneInfo findBySn(@Param("sn") String sn);

    /**
     * 新增无人机记录。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    int insert(DroneInfo drone);

    /**
     * 更新无人机记录。
     *
     * @param drone 无人机实体
     * @return 受影响行数
     */
    int update(DroneInfo drone);

    /**
     * 逻辑删除记录。
     *
     * @param id 无人机主键
     * @return 受影响行数
     */
    int softDelete(@Param("id") Long id);
}
