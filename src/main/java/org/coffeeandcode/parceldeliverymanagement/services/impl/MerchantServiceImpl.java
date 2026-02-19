package org.coffeeandcode.parceldeliverymanagement.services.impl;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Merchant;
import org.coffeeandcode.parceldeliverymanagement.repositories.MerchantRepository;
import org.coffeeandcode.parceldeliverymanagement.services.MerchantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public Merchant registerMerchant(Merchant merchant) {
        merchant.setTenantId("dev_default");
        // 1. Auto-generate a unique Merchant Code if not present
        if (merchant.getMerchantCode() == null || merchant.getMerchantCode().isEmpty()) {
            // Logic: MER- + random 6 chars (You can make this smarter later)
            String code = "MER-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            merchant.setMerchantCode(code);
        }

        // 2. Check for duplicate email
        if (merchant.getEmail() != null && merchantRepository.findByEmail(merchant.getEmail()).isPresent()) {
            throw new RuntimeException("Merchant with this email already exists");
        }
        return merchantRepository.save(merchant);
    }

    @Override
    @Transactional(readOnly = true)
    public Merchant getMerchantByCode(String code) {
        return merchantRepository.findByMerchantCode(code)
                .orElseThrow(() -> new RuntimeException("Merchant not found: " + code));
    }

    @Override
    @Transactional(readOnly = true)
    public Merchant getMerchantById(Long id) {
        return merchantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant ID not found"));
    }

    @Override
    public List<Merchant> getAllMerchants() {
        return merchantRepository.findAll();
    }
}