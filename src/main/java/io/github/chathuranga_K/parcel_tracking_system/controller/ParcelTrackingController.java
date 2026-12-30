package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.model.Parcel;
import io.github.chathuranga_K.parcel_tracking_system.service.ParcelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping("/track")
public class ParcelTrackingController {
    private final ParcelService parcelService;

    public ParcelTrackingController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @GetMapping("/search")
    public String showTrackingPage() {
        return "track/search";
    }

    @GetMapping("/result")
    public String showTrackingResult(@RequestParam String trackingId, Model model) {
        Optional<Parcel> parcel = parcelService.findByTrackingId(trackingId);
        if (parcel.isPresent()) {
            model.addAttribute("parcel", parcel.get());
            model.addAttribute("history", parcelService.getHistory(parcel.get().getId()));
        }
        else {
            model.addAttribute("notFound", true);
        }
        return "track/result";
    }
}
