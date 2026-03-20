package com.example.notify.service;

import com.example.notify.entity.Task;
import com.example.notify.entity.Vendor;
import com.example.notify.repository.TaskRepository;
import com.example.notify.repository.VendorRepository;
import com.example.notify.util.TemplateUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NotificationWorker {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private VendorRepository vendorRepository;
    private RestTemplate restTemplate = new RestTemplate();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Scheduled(fixedDelay = 1000) // 每秒执行一次
    @Transactional
    public void processTasks() {
        LocalDateTime now = LocalDateTime.now();
        List<Task> tasks = taskRepository.findByStatusAndNextRetryTimeBefore("PENDING", now);
        for (Task task : tasks) {
            // 乐观锁：先更新状态为PROCESSING防止重复处理（简单版本）
            int updated = taskRepository.updateStatus(task.getId(), "PROCESSING");
            if (updated == 0) continue; // 已被其他worker处理

            Vendor vendor = vendorRepository.findById(task.getVendorId()).orElse(null);
            if (vendor == null) {
                task.setStatus("FAILED");
                taskRepository.save(task);
                continue;
            }

            // 组装请求
            String url = vendor.getUrl();
            String body = TemplateUtil.render(vendor.getBodyTemplate(), task.getPayload(), objectMapper);
            // 简化：headers转Map
            // 发送HTTP请求
            try {
                // 实际发送（这里用RestTemplate同步发送）
                // 可设置超时
                // 示例：restTemplate.postForObject(url, body, String.class);
                // 假设成功
                task.setStatus("SUCCESS");
            } catch (Exception e) {
                // 失败处理
                task.setRetryCount(task.getRetryCount() + 1);
                if (task.getRetryCount() < task.getMaxRetries()) {
                    // 指数退避：1分钟、2分钟、4分钟
                    long delaySeconds = 60L * (1L << (task.getRetryCount() - 1));
                    task.setNextRetryTime(LocalDateTime.now().plusSeconds(delaySeconds));
                    task.setStatus("PENDING");
                } else {
                    task.setStatus("FAILED");
                }
            }
            task.setUpdatedAt(LocalDateTime.now());
            taskRepository.save(task);
        }
    }
}