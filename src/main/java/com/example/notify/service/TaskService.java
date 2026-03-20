package com.example.notify.service;

import com.example.notify.entity.Task;
import com.example.notify.entity.Vendor;
import com.example.notify.repository.TaskRepository;
import com.example.notify.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TaskService {
    @Autowired
    private VendorRepository vendorRepository;
    @Autowired
    private TaskRepository taskRepository;

    @Transactional
    public Task createTask(String vendorId, Object payload) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown vendor: " + vendorId));
        Task task = new Task();
        task.setVendorId(vendorId);
        task.setPayload(payload.toString()); // 简单转换，实际可用ObjectMapper
        task.setStatus("PENDING");
        task.setRetryCount(0);
        task.setMaxRetries(3);
        task.setNextRetryTime(LocalDateTime.now());
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }
}