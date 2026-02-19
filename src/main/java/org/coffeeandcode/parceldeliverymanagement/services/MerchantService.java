package org.coffeeandcode.parceldeliverymanagement.services;

import org.coffeeandcode.parceldeliverymanagement.entities.Merchant;

import java.util.List;

public interface MerchantService {
    Merchant registerMerchant(Merchant merchant);
    Merchant getMerchantByCode(String code);
    Merchant getMerchantById(Long id);
    List<Merchant> getAllMerchants();
}