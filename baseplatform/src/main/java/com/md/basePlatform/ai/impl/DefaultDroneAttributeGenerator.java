package com.md.basePlatform.ai.impl;

import com.md.basePlatform.ai.DroneAttributeGenerator;
import com.md.basePlatform.domain.dto.DroneCreateRequest;
import org.springframework.stereotype.Component;

/**
 * 默认 AI 生成器实现。
 */
@Component
public class DefaultDroneAttributeGenerator implements DroneAttributeGenerator {

    /**
     * 生成兜底的规格说明 JSON 文本。
     *
     * @param request 新增请求参数
     * @return 生成后的规格说明
     */
    @Override
    public String generateSpec(DroneCreateRequest request) {
        return "{\"model\":\"" + request.getModel()
                + "\",\"manufacturer\":\"" + request.getManufacturer()
                + "\",\"suggestedPayloadKg\":5.0,\"suggestedRangeKm\":20.0}";
    }
}
