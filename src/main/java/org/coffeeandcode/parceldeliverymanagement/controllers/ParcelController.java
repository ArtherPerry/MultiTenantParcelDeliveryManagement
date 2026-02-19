package org.coffeeandcode.parceldeliverymanagement.controllers;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Parcel;
import org.coffeeandcode.parceldeliverymanagement.entities.ParcelSize;
import org.coffeeandcode.parceldeliverymanagement.services.MerchantService;
import org.coffeeandcode.parceldeliverymanagement.services.ParcelService;
import org.coffeeandcode.parceldeliverymanagement.services.TownshipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parcels")
@RequiredArgsConstructor
public class ParcelController {

    private final ParcelService parcelService;
    private final TownshipService townshipService;
    private final MerchantService merchantService;

    // 1. Show the "Create Parcel" Form
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        // We pass an empty object to bind form data to
        model.addAttribute("parcel", new Parcel());

        // Pass lists for the Dropdowns
        model.addAttribute("townships", townshipService.getAllActiveTownships());
        model.addAttribute("merchants", merchantService.getAllMerchants());

        // Pass Enums for Dropdowns (e.g., Small, Medium, Large)
        model.addAttribute("parcelSizes", ParcelSize.values());

        // Returns the HTML file: src/main/resources/templates/parcels/create.html
        return "parcels/create";
    }

    // 2. Handle Form Submission
    @PostMapping("/save")
    public String saveParcel(@ModelAttribute("parcel") Parcel parcel,
                             @RequestParam("merchantId") Long merchantId,
                             @RequestParam("townshipId") Long townshipId) {

        // Call the service to handle business logic (price calc, tracking ID gen)
        parcelService.createParcel(parcel, merchantId, townshipId);

        // Redirect to list page (Post-Redirect-Get pattern)
        return "redirect:/parcels/list";
    }

    // 3. List All Parcels (Simple view for now)
    @GetMapping("/list")
    public String listParcels(Model model) {
        // We will implement a 'getAllParcels' in service later
        // model.addAttribute("parcels", parcelService.getAllParcels());
        return "parcels/list";
    }
}