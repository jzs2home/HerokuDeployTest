package com.tzu.controllers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final JdbcTemplate jdbcTemplate;
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public DashboardController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("customerCount", count("SELECT COUNT(*) FROM customer_list"));
        model.addAttribute("countryCount", count("SELECT COUNT(DISTINCT country) FROM customer_list"));
        model.addAttribute("memberCount", count("SELECT COUNT(*) FROM members"));
        model.addAttribute("databaseStatus", databaseStatus());
        model.addAttribute("lastUpdated", LocalDateTime.now().format(TIME_FORMAT));
        return "dashboard";
    }

    private int count(String sql) {
        try {
            Integer value = jdbcTemplate.queryForObject(sql, Integer.class);
            return value == null ? 0 : value;
        } catch (RuntimeException exception) {
            return 0;
        }
    }

    private String databaseStatus() {
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return "已連線";
        } catch (RuntimeException exception) {
            return "待確認";
        }
    }
}
