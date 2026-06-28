package com.fakenews.detector.controller;

import com.fakenews.detector.service.DetectionService;
import com.fakenews.detector.service.HistoryManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DetectionService detectionService;

    public AdminController(DetectionService detectionService) {
        this.detectionService = detectionService;
    }

    @GetMapping
    public String adminDashboard(Model model) {
        HistoryManager hm = detectionService.getHistoryManager();
        
        // Add statistics
        model.addAttribute("totalCount", hm.getTotalCount());
        model.addAttribute("fakeCount", hm.getFakeCount());
        model.addAttribute("suspiciousCount", hm.getSuspiciousCount());
        model.addAttribute("realCount", hm.getRealCount());
        model.addAttribute("fakeRate", String.format("%.1f", hm.getFakeRatePercentage()));
        model.addAttribute("suspiciousRate", String.format("%.1f", hm.getSuspiciousRatePercentage()));
        model.addAttribute("realRate", String.format("%.1f", hm.getRealRatePercentage()));

        // Add lists
        model.addAttribute("indianSources", detectionService.getSourceManager().getTrustedIndianSources());
        model.addAttribute("intlSources", detectionService.getSourceManager().getTrustedInternationalSources());
        model.addAttribute("suspiciousKeywords", detectionService.getKeywordManager().getSuspiciousKeywords());
        model.addAttribute("trustedKeywords", detectionService.getKeywordManager().getTrustedKeywords());
        model.addAttribute("analyzedArticles", hm.getAllResults());

        return "admin";
    }

    @PostMapping("/source/add")
    public String addSource(@RequestParam String name, @RequestParam String type) {
        if ("indian".equalsIgnoreCase(type)) {
            detectionService.getSourceManager().addIndianSource(name);
        } else if ("international".equalsIgnoreCase(type)) {
            detectionService.getSourceManager().addInternationalSource(name);
        }
        return "redirect:/admin";
    }

    @PostMapping("/source/delete")
    public String deleteSource(@RequestParam String name, @RequestParam String type) {
        if ("indian".equalsIgnoreCase(type)) {
            detectionService.getSourceManager().removeIndianSource(name);
        } else if ("international".equalsIgnoreCase(type)) {
            detectionService.getSourceManager().removeInternationalSource(name);
        }
        return "redirect:/admin";
    }

    @PostMapping("/keyword/add")
    public String addKeyword(@RequestParam String keyword, @RequestParam String type) {
        if ("suspicious".equalsIgnoreCase(type)) {
            detectionService.getKeywordManager().addSuspiciousKeyword(keyword);
        } else if ("trusted".equalsIgnoreCase(type)) {
            detectionService.getKeywordManager().addTrustedKeyword(keyword);
        }
        return "redirect:/admin";
    }

    @PostMapping("/keyword/delete")
    public String deleteKeyword(@RequestParam String keyword, @RequestParam String type) {
        if ("suspicious".equalsIgnoreCase(type)) {
            detectionService.getKeywordManager().removeSuspiciousKeyword(keyword);
        } else if ("trusted".equalsIgnoreCase(type)) {
            detectionService.getKeywordManager().removeTrustedKeyword(keyword);
        }
        return "redirect:/admin";
    }
}
