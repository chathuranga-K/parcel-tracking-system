package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.service.ParcelService;
import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// http://localhost:8080/parcels
@Controller
@RequestMapping("/parcels")
public class ParcelController {
    private final ParcelService parcelService;

    // Constructor for ParcelService
    public ParcelController(ParcelService parcelService, PostOfficeService postOfficeService) {
        this.parcelService = parcelService;
    }

    // http://localhost:8080/parcels
    // Get all parcels and display them in the parcels.html page
    @GetMapping
    public String getAllParcels(Model model) {
        model.addAttribute("parcels", parcelService.findAll());
        return "parcels/index";
    }

    // http://localhost:8080/parcels/new
    // Redirects to the form to create a new parcel
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("parcel", new Parcel());
        return "parcels/form";
    }

    // redirects to the form to edit an existing parcel with the given id
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Parcel parcel = parcelService.findById(id);
        model.addAttribute("parcel", parcel);
        return "parcels/editForm";
    }

    // Get the form data and save it to the database
    @PostMapping
    public String save(@ModelAttribute Parcel parcel) {
        parcelService.save(parcel);
        return "redirect:/parcels";
    }

    // Update the parcel with the given id and save it to the database
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Parcel parcel) {
        parcel.setId(id);
        parcelService.save(parcel);
        return "redirect:/parcels";
    }

    // Delete the parcel with the given id and redirect to the parcels page
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        parcelService.deleteById(id);
        return "redirect:/parcels";
    }
}
