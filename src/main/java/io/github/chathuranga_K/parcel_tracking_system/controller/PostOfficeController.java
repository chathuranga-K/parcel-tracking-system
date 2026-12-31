package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.model.PostOffice;
import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// http://localhost:8080/post-offices
@Controller
@RequestMapping("/post-offices")
public class PostOfficeController {
    private final PostOfficeService postOfficeService;

    // Constructor for PostOfficeService
    public PostOfficeController(PostOfficeService postOfficeService) {
        this.postOfficeService = postOfficeService;
    }

    // ---------- HTML endpoints for displaying and managing post offices web pages ----------

    // http://localhost:8080/post-offices/index
    // Get all post offices and display them in the index.html page
    @GetMapping
    public String getAllPostOffices(Model model) {
        model.addAttribute("postOffices", postOfficeService.findAll());
        return "post-offices/index";
    }

    // http://localhost:8080/post-offices/new
    // Redirects to the form to create a new post office
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("postOffice", new PostOffice());
        return "post-offices/form";
    }

    // redirects to the form to edit an existing post office with the given id
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        PostOffice postOffice = postOfficeService.findById(id);
        model.addAttribute("postOffice", postOffice);
        return "post-offices/editForm";
    }

    // Get the form data and save it to the database
    @PostMapping
    public String save(@Valid @ModelAttribute PostOffice postOffice, BindingResult bindingResult, Model model) {
        // Check if there are any validation errors and show an error message
        if (bindingResult.hasErrors()) {
            model.addAttribute("postOffice", postOffice);
            return "post-offices/form";
        }
        else {
            postOfficeService.save(postOffice);
        }
        return "redirect:/post-offices";
    }

    // Update the post office with the given id and save it to the database
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute PostOffice postOffice, BindingResult bindingResult, Model model) {
        // Check if there are any validation errors and show an error message
        if (bindingResult.hasErrors()) {
            model.addAttribute("postOffice", postOffice);
            return "post-offices/editForm";
        }
        else {
            postOffice.setId(id);
            postOfficeService.save(postOffice);
        }
        return "redirect:/post-offices";
    }

    // Delete the post office with the given id and redirect to the post offices page
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        // Delete a post office that has parcels linked to it gets an error message
        try{
            postOfficeService.deleteById(id);
        }
        catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/post-offices";
    }
}