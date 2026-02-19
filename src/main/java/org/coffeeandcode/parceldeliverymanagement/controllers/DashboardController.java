package org.coffeeandcode.parceldeliverymanagement.controllers;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.services.ParcelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    // We will inject services later for real counts
    // private final ParcelService parcelService;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        // Mock Data for the View
        model.addAttribute("totalParcels", 124);
        model.addAttribute("pendingCount", 45);
        model.addAttribute("deliveredCount", 70);
        model.addAttribute("revenue", 250000);
        return "dashboard"; // templates/dashboard.html
    }
}