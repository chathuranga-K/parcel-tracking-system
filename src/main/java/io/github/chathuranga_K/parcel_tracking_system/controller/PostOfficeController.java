package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/post-offices")
public class PostOfficeController {
    private final PostOfficeService postOfficeService;

    // Constructor for PostOfficeService
    public PostOfficeController(PostOfficeService postOfficeService) {
        this.postOfficeService = postOfficeService;
    }

    @GetMapping
    public String getAllPostOffices(Model model) {
        model.addAttribute("postOffices", postOfficeService.findAll());
        return "index";
    }
}
