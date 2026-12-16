package com.quickbite.order_service.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test-log")
public class TestLogController {
    private static final Logger log = LoggerFactory.getLogger(TestLogController.class);

    @GetMapping
    public String testLogs() {
        log.info(" Đây là log mức INFO — yêu cầu xử lý thành công");
        log.warn(" Đây là log mức WARN — cảnh báo cần lưu ý");
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            log.error(" Đây là log mức ERROR — có ngoại lệ xảy ra", e);
        }
        return " Xem log tại console hoặc file logs/application.json.log";
    }
}
