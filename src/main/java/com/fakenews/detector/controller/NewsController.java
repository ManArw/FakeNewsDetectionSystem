package com.fakenews.detector.controller;

import com.fakenews.detector.model.AnalysisResult;
import com.fakenews.detector.model.News;
import com.fakenews.detector.service.DetectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class NewsController {

    private final DetectionService detectionService;

    public NewsController(DetectionService detectionService) {
        this.detectionService = detectionService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/analyze")
    public String analyzeForm(Model model) {
        model.addAttribute("news", new News());
        // Add trusted sources list so the user can easily select one in a dropdown, but also type one
        model.addAttribute("indianSources", detectionService.getSourceManager().getTrustedIndianSources());
        model.addAttribute("intlSources", detectionService.getSourceManager().getTrustedInternationalSources());
        return "analyze";
    }

    @PostMapping("/analyze")
    public String performAnalysis(@ModelAttribute News news) {
        AnalysisResult result = detectionService.analyzeNews(news);
        return "redirect:/result/" + result.getNewsId();
    }

    @GetMapping("/result/{id}")
    public String showResult(@PathVariable String id, Model model) {
        AnalysisResult result = detectionService.getHistoryManager().getResultById(id);
        if (result == null) {
            return "redirect:/";
        }
        model.addAttribute("result", result);
        return "result";
    }

    @GetMapping("/history")
    public String showHistory(Model model) {
        List<AnalysisResult> results = detectionService.getHistoryManager().getAllResults();
        model.addAttribute("historyList", results);
        return "history";
    }

    @PostMapping("/history/clear")
    public String clearHistory() {
        detectionService.getHistoryManager().clearHistory();
        return "redirect:/history";
    }
}
