package org.coffeeandcode.parceldeliverymanagement.controllers;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Merchant;
import org.coffeeandcode.parceldeliverymanagement.services.MerchantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("merchants", merchantService.getAllMerchants());
        model.addAttribute("newMerchant", new Merchant());
        return "merchants/index";
    }

    @PostMapping
    public String saveMerchant(@ModelAttribute("newMerchant") Merchant merchant) {
        merchantService.registerMerchant(merchant);
        return "redirect:/merchants";
    }
}