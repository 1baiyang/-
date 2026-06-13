package com.md.basePlatform.ai;

import com.md.basePlatform.domain.dto.DroneCreateRequest;

/**
 * AI 属性生成器接口。
 */
public interface DroneAttributeGenerator {

    /**
     * 根据无人机创建请求生成规格说明文本。
     *
     * @param request 新增请求参数
     * @return 生成后的规格说明 JSON 文本
     */
    String generateSpec(DroneCreateRequest request);
}
