package com.md.basePlatform.domain;

import java.io.Serializable;

public class Drone implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String model;
    private String manufacturer;
    private Integer flightTime; // 飞行时间（分钟）
    private Integer maxSpeed; // 最大速度（km/h）
    private Double weight; // 重量（kg）
    private Double payload; // 有效载荷（kg）
    private String status; // 状态：可用、维护中、故障
    private String aiAttributes; // AI生成的属性（JSON格式）
    private String createdAt;
    private String updatedAt;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getFlightTime() {
        return flightTime;
    }

    public void setFlightTime(Integer flightTime) {
        this.flightTime = flightTime;
    }

    public Integer getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(Integer maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getPayload() {
        return payload;
    }

    public void setPayload(Double payload) {
        this.payload = payload;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAiAttributes() {
        return aiAttributes;
    }

    public void setAiAttributes(String aiAttributes) {
        this.aiAttributes = aiAttributes;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
