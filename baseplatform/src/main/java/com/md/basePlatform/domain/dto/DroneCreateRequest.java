package com.md.basePlatform.domain.dto;

import javax.validation.constraints.NotBlank;

/**
 * 新增无人机请求对象。
 * 专门接收前端传过来的 “新增无人机” 数据
 */
public class DroneCreateRequest {

    @NotBlank
    private String sn;
    @NotBlank
    private String name;
    @NotBlank
    private String model;
    @NotBlank
    private String manufacturer;
    private String status;

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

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
