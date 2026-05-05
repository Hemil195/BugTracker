package com.example.bugtracker.controller;

import com.example.bugtracker.model.Bug;
import com.example.bugtracker.model.BugStatus;
import com.example.bugtracker.service.BugService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Locale;

@Controller
public class WebController {

    private final BugService bugService;

    public WebController(BugService bugService) {
        this.bugService = bugService;
    }

    @GetMapping("/")
    public String index(Model model, @RequestParam(defaultValue = "ALL") String statusFilter) {
        List<Bug> bugs;
        String normalizedFilter = normalizeFilter(statusFilter);

        if ("ALL".equals(normalizedFilter)) {
            bugs = bugService.getAllBugs();
        } else {
            bugs = bugService.getBugsByStatus(normalizedFilter);
        }

        model.addAttribute("bugs", bugs);
        model.addAttribute("statusFilter", normalizedFilter);
        model.addAttribute("newBug", new Bug());

        return "index";
    }

    @PostMapping("/create-bug")
    public String createBug(
            Bug newBug,
            @RequestParam(defaultValue = "ALL") String statusFilter,
            RedirectAttributes redirectAttributes) {
        try {
            bugService.createBug(newBug);
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/?statusFilter=" + normalizeFilter(statusFilter);
    }

    @PostMapping("/update-status")
    public String updateStatus(
            @RequestParam Long id,
            @RequestParam String newStatus,
            @RequestParam(defaultValue = "ALL") String statusFilter,
            RedirectAttributes redirectAttributes) {
        try {
            bugService.updateBugStatus(id, BugStatus.from(newStatus));
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/?statusFilter=" + normalizeFilter(statusFilter);
    }

    private String normalizeFilter(String statusFilter) {
        if (statusFilter == null || statusFilter.trim().isEmpty()) {
            return "ALL";
        }

        String normalized = statusFilter.trim().toUpperCase(Locale.ROOT);
        if ("ALL".equals(normalized)) {
            return normalized;
        }

        try {
            return BugStatus.from(normalized).name();
        } catch (IllegalArgumentException ex) {
            return "ALL";
        }
    }
}
