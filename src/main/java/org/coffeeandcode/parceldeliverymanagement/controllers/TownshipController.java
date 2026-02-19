package org.coffeeandcode.parceldeliverymanagement.controllers;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Township;
import org.coffeeandcode.parceldeliverymanagement.services.TownshipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/townships")
@RequiredArgsConstructor
public class TownshipController {

    private final TownshipService townshipService;

    // Combined View: Show List + Prepare Form for Modal
    @GetMapping
    public String index(Model model) {
        model.addAttribute("townships", townshipService.getAllActiveTownships());
        // We pass a new object for the Modal Form to bind to
        model.addAttribute("newTownship", new Township());
        return "townships/index";
    }

    @PostMapping
    public String saveTownship(@ModelAttribute("newTownship") Township township) {
        township.setActive(true);
        townshipService.createTownship(township);
        return "redirect:/townships"; // Reload the same page
    }
}