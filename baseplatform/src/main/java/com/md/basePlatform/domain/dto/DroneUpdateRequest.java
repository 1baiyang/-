package com.md.basePlatform.domain.dto;

import javax.validation.constraints.NotBlank;

/**
 * 更新无人机请求对象。
 * 接收前端 “编辑 / 修改无人机” 时传过来的数据
 */
public class DroneUpdateRequest {

    @NotBlank
    private String name;
    @NotBlank
    private String model;
    @NotBlank
    private String manufacturer;
    private String status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
