package com.md.basePlatform.service.impl;

import com.md.basePlatform.ai.DroneAttributeGenerator;
import com.md.basePlatform.domain.dto.DroneCreateRequest;
import com.md.basePlatform.domain.dto.DroneUpdateRequest;
import com.md.basePlatform.domain.entity.DroneInfo;
import com.md.basePlatform.exception.BizException;
import com.md.basePlatform.repository.DroneRepository;
import com.md.basePlatform.service.DroneService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 无人机服务实现类。
 */
@Service
public class DroneServiceImpl implements DroneService {

    private final DroneRepository droneRepository;
    private final DroneAttributeGenerator droneAttributeGenerator;

    public DroneServiceImpl(DroneRepository droneRepository, DroneAttributeGenerator droneAttributeGenerator) {
        this.droneRepository = droneRepository;
        this.droneAttributeGenerator = droneAttributeGenerator;
    }

    /**
     * 查询全部无人机。
     *
     * @return 无人机列表
     */
    @Override
    public List<DroneInfo> listAll() {
        return droneRepository.findAll();
    }

    /**
     * 按主键查询单个无人机。
     *
     * @param id 无人机主键
     * @return 无人机信息
     */
    @Override
    public DroneInfo getById(Long id) {
        DroneInfo drone = droneRepository.findById(id);
        if (drone == null) {
            throw new BizException(404, "drone not found");
        }
        return drone;
    }

    /**
     * 新增无人机。
     *
     * @param request 新增请求参数
     * @return 新增后的无人机信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public DroneInfo create(DroneCreateRequest request) {
        if (droneRepository.findBySn(request.getSn()) != null) {
            throw new BizException(409, "drone sn already exists");
        }
        DroneInfo drone = new DroneInfo();
        drone.setSn(request.getSn());
        drone.setName(request.getName());
        drone.setModel(request.getModel());
        drone.setManufacturer(request.getManufacturer());
        drone.setStatus(request.getStatus() == null ? "IDLE" : request.getStatus());
        drone.setDeleted(0);
        drone.setCreatedAt(LocalDateTime.now());
        drone.setUpdatedAt(LocalDateTime.now());
        drone.setAiGeneratedSpec(droneAttributeGenerator.generateSpec(request));
        droneRepository.insert(drone);
        return drone;
    }

    /**
     * 更新无人机。
     *
     * @param id 无人机主键
     * @param request 更新请求参数
     * @return 更新后的无人机信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public DroneInfo update(Long id, DroneUpdateRequest request) {
        DroneInfo existing = getById(id);
        existing.setName(request.getName());
        existing.setModel(request.getModel());
        existing.setManufacturer(request.getManufacturer());
        existing.setStatus(request.getStatus() == null ? existing.getStatus() : request.getStatus());
        existing.setUpdatedAt(LocalDateTime.now());
        droneRepository.update(existing);
        return existing;
    }

    /**
     * 删除无人机（逻辑删除）。
     *
     * @param id 无人机主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        getById(id);
        droneRepository.softDelete(id);
    }

    /**
     * 重新生成 AI 规格说明。
     *
     * @param id 无人机主键
     * @return 更新后的无人机信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public DroneInfo regenerateAiSpec(Long id) {
        DroneInfo existing = getById(id);
        DroneCreateRequest request = new DroneCreateRequest();
        request.setSn(existing.getSn());
        request.setName(existing.getName());
        request.setModel(existing.getModel());
        request.setManufacturer(existing.getManufacturer());
        request.setStatus(existing.getStatus());
        existing.setAiGeneratedSpec(droneAttributeGenerator.generateSpec(request));
        existing.setUpdatedAt(LocalDateTime.now());
        droneRepository.update(existing);
        return existing;
    }
}
