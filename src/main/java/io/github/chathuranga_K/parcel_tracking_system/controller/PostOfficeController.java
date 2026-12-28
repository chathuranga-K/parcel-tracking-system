package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.model.PostOffice;
import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

// http://localhost:8080/post-offices
@Controller
@RequestMapping("/post-offices")
public class PostOfficeController {
    private final PostOfficeService postOfficeService;

    // Constructor for PostOfficeService
    public PostOfficeController(PostOfficeService postOfficeService) {
        this.postOfficeService = postOfficeService;
    }

    // http://localhost:8080/post-offices/index
    // Get all post offices and display them in the index.html page
    @GetMapping
    public String getAllPostOffices(Model model) {
        model.addAttribute("postOffices", postOfficeService.findAll());
        return "index";
    }

    // http://localhost:8080/post-offices/new
    // Redirects to the form to create a new post office
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("postOffice", new PostOffice());
        return "form";
    }

    // Get the form data and save it to the database
    @PostMapping
    public String save(@ModelAttribute PostOffice postOffice) {
        postOfficeService.save(postOffice);
        return "redirect:/post-offices";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        PostOffice postOffice = postOfficeService.findById(id);
        model.addAttribute("postOffice", postOffice);
        return "editForm";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute PostOffice postOffice) {
        postOffice.setId(id);
        postOfficeService.save(postOffice);
        return "redirect:/post-offices";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        postOfficeService.deleteById(id);
        return "redirect:/post-offices";
    }
}
