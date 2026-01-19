package org.merchantapp.merchants.resource;

import org.merchantapp.merchants.service.MerchantAddressService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.merchantapp.merchants.service.dto.MerchantDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/merchant_address")
public class MerchantAddressResources {
    private final MerchantAddressService merchantAddressService;


    public MerchantAddressResources(MerchantAddressService merchantAddressService) {
        this.merchantAddressService = merchantAddressService;
    }

    @PostMapping
    public ResponseEntity<MerchantAddressDTO> createMerchantAddress(@RequestBody MerchantAddressDTO merchantAddressDTO) {
        try {
            MerchantAddressDTO created = merchantAddressService.save(merchantAddressDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        }

    }