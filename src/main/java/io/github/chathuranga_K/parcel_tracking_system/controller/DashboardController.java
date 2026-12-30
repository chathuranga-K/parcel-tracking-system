package io.github.chathuranga_K.parcel_tracking_system.controller;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import io.github.chathuranga_K.parcel_tracking_system.service.ParcelService;
import io.github.chathuranga_K.parcel_tracking_system.service.PostOfficeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {
    private final PostOfficeService postOfficeService;
    private final ParcelService parcelService;

    public DashboardController(PostOfficeService postOfficeService, ParcelService parcelService) {
        this.postOfficeService = postOfficeService;
        this.parcelService = parcelService;
    }

    @GetMapping
    public String showDashboard(Model model) {
        Map<ParcelStatus, Long> parcelCounts = new LinkedHashMap<>();

        // Count parcels for each status and stores them in the map
        for (ParcelStatus status : ParcelStatus.values()) {
            parcelCounts.put(status, parcelService.countParcelsByStatus(status));
        }
        model.addAttribute("parcelCounts", parcelCounts);                                           // Add parcel counts to the model
        model.addAttribute("activePostOfficeCount", postOfficeService.countActivePostOffices());    // Add active post office count to the model
        model.addAttribute("recentUpdates", parcelService.getRecentUpdates());                      // Add recent parcel update records to the model
        return "dashboard/index";
    }
}
