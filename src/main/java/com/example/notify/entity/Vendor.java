package com.example.notify.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "vendors")
@Data
public class Vendor {
    @Id
    private String id;
    @Column(nullable = false)
    private String url;
    @Column(columnDefinition = "TEXT")
    private String headers; // JSON格式存储
    @Column(columnDefinition = "TEXT")
    private String bodyTemplate; // 简单模板字符串
    private Integer timeoutMs = 5000;

}