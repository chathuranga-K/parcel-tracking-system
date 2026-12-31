package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.enums.Category;
import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.service.ParcelService;
import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

// http://localhost:8080/parcels
@Controller
@RequestMapping("/parcels")
public class ParcelController {
    private final ParcelService parcelService;
    private final PostOfficeService postOfficeService;

    // Constructor for ParcelService
    public ParcelController(ParcelService parcelService, PostOfficeService postOfficeService) {
        this.parcelService = parcelService;
        this.postOfficeService = postOfficeService;
    }

    // ---------- HTML endpoints for displaying and managing parcels web pages ----------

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
        model.addAttribute("parcel", new Parcel());                     // Add a new Parcel object to the model
        model.addAttribute("categories", Category.values());            // Add all Category enum values to the model
        model.addAttribute("statuses", ParcelStatus.values());          // Add all ParcelStatus enum values to the model
        model.addAttribute("postOffices", postOfficeService.findAll()); // Add all PostOffice objects to the model
        return "parcels/form";
    }

    // redirects to the form to edit an existing parcel with the given id
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("parcel", parcelService.findById(id));       // Add the parcel with the given id to the model
        model.addAttribute("postOffices", postOfficeService.findAll()); // Add all PostOffice objects to the model
        model.addAttribute("categories", Category.values());            // Add all Category enum values to the model
        model.addAttribute("statuses", ParcelStatus.values());          // Add all ParcelStatus enum values to the model
        return "parcels/editForm";
    }

    // Get the form data and save it to the database
    @PostMapping
    public String save(@Valid @ModelAttribute Parcel parcel,
                       BindingResult bindingResult,
                       @RequestParam Long originLocation,
                       @RequestParam Long destinationLocation,
                       Model model) {
        parcel.setTrackingId(parcelService.generateTrackingId());                       // Generate tracking ID
        parcel.setStatus(ParcelStatus.REGISTERED);                                      // Set status to REGISTERED
        parcel.setOriginLocation(postOfficeService.findById(originLocation));           // Set originLocation to the PostOffice by given id
        parcel.setCurrentLocation(postOfficeService.findById(originLocation));          // Set currentLocation as the origin location
        parcel.setDestinationLocation(postOfficeService.findById(destinationLocation)); // Set destinationLocation to the PostOffice by given id
        parcel.setRegisteredDate(LocalDateTime.now());                                  // Set registeredDate to current date and time

        // Validate the form data and return to the form if there are errors
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", Category.values());            // Add all Category enum values to the model
            model.addAttribute("statuses", ParcelStatus.values());          // Add all ParcelStatus enum values to the model
            model.addAttribute("postOffices", postOfficeService.findAll()); // Add all PostOffice objects to the model
            return "parcels/form";
        }
        else {
            parcelService.save(parcel);                                                     // Save the parcel to the database
            return "redirect:/parcels";
        }
    }

    // Update the parcel with the given Id and save it to the database
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Parcel parcel, BindingResult bindingResult, Model model) {
        Parcel savedParcel = parcelService.findById(id); // Find the parcel by given id
        if (bindingResult.hasErrors()) {
            parcel.setRegisteredDate(savedParcel.getRegisteredDate());              // Update the Registered Date
            parcel.setOriginLocation(savedParcel.getOriginLocation());              // Update the Origin Location
            parcel.setDestinationLocation(savedParcel.getDestinationLocation());    // Update the Destination Location
            model.addAttribute("categories", Category.values());            // Add all Category enum values to the model
            model.addAttribute("statuses", ParcelStatus.values());          // Add all ParcelStatus enum values to the model
            model.addAttribute("postOffices", postOfficeService.findAll()); // Add all PostOffice objects to the model
            return "parcels/editForm";
        }
        else {
            parcel.setId(id);                       // Set the id of the parcel by given id
            parcelService.save(parcel);             // Save the parcel to the database
            return "redirect:/parcels";
        }
    }

    // Delete the parcel with the given id and redirect to the parcels page
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        parcelService.deleteById(id);
        return "redirect:/parcels";
    }

    // Show the form to update the parcel status by Id
    @GetMapping("/{id}/status")
    public String showStatusForm(@PathVariable Long id, Model model) {
        Parcel parcel = parcelService.findById(id);

        model.addAttribute("parcel", parcel);                                       // Add the parcel by given id to the model
        model.addAttribute("nextStatuses", parcel.getStatus().getNextStatuses());   // Add the next possible statuses to the model
        return "parcels/status";
    }

    // Updates the parcel status by ID and saves the change and redirects to the parcels page
    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam ParcelStatus parcelStatus) {
        parcelService.updateStatus(id, parcelStatus);
        return "redirect:/parcels";
    }

    // Show history records of the parcel by given id
    @GetMapping("/{id}/history")
    public String showHistory(@PathVariable Long id, Model model) {
        model.addAttribute("parcel", parcelService.findById(id));           // Add the parcelId to the model
        model.addAttribute("history", parcelService.getHistory(id));        // Add the history records to the model
        return "parcels/history";
    }
}
