package com.md.basePlatform.controller;

import com.md.basePlatform.common.ApiResponse;
import com.md.basePlatform.domain.dto.DroneCreateRequest;
import com.md.basePlatform.domain.dto.DroneUpdateRequest;
import com.md.basePlatform.domain.entity.DroneInfo;
import com.md.basePlatform.service.DroneService;
import java.util.List;
import javax.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 无人机管理控制器。
 * 这是无人机管理的 SpringBoot 控制器，统一提供页面跳转 + 增删改查 + AI 生成规格接口，所有接口返回标准化格式，并做了参数校验。
 */
@Controller
@Validated
@RequestMapping("/drones")
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 渲染无人机列表页面。
     *
     * @param model Spring 页面模型
     * @return 模板名称
     */
    @GetMapping("/page")
    public String page(Model model) {
        model.addAttribute("drones", droneService.listAll());
        return "drone/list";
    }

    /**
     * 查询全部无人机。
     *
     * @return 无人机列表
     */
    @GetMapping
    @ResponseBody
    public ApiResponse<List<DroneInfo>> list() {
        return ApiResponse.success(droneService.listAll());
    }

    /**
     * 按主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机详情
     */
    @GetMapping("/{id}")
    @ResponseBody
    public ApiResponse<DroneInfo> detail(@PathVariable Long id) {
        return ApiResponse.success(droneService.getById(id));
    }

    /**
     * 新增无人机。
     *
     * @param request 新增请求参数
     * @return 新增后的无人机信息
     */
    @PostMapping
    @ResponseBody
    public ApiResponse<DroneInfo> create(@Valid @RequestBody DroneCreateRequest request) {
        return ApiResponse.success(droneService.create(request));
    }

    /**
     * 更新无人机。
     *
     * @param id 无人机主键
     * @param request 更新请求参数
     * @return 更新后的无人机信息
     */
    @PutMapping("/{id}")
    @ResponseBody
    public ApiResponse<DroneInfo> update(@PathVariable Long id, @Valid @RequestBody DroneUpdateRequest request) {
        return ApiResponse.success(droneService.update(id, request));
    }

    /**
     * 删除无人机。
     *
     * @param id 无人机主键
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ApiResponse<Void> delete(@PathVariable Long id) {
        droneService.delete(id);
        return ApiResponse.success(null);
    }

    /**
     * 重新生成 AI 属性。
     *
     * @param id 无人机主键
     * @return 更新后的无人机信息
     */
    @PostMapping("/{id}/ai-generate")
    @ResponseBody
    public ApiResponse<DroneInfo> regenerate(@PathVariable Long id) {
        return ApiResponse.success(droneService.regenerateAiSpec(id));
    }
}
