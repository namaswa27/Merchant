package org.merchantapp.merchants.resource;

import org.merchantapp.merchants.service.MerchantContactInformationService;
import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;
import org.merchantapp.merchants.service.dto.MerchantDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/merchant_contact_information")



public class MerchantContactInformationResource {

    private final MerchantContactInformationService merchantContactInformationService;

    public MerchantContactInformationResource(MerchantContactInformationService merchantContactInformationService) {
        this.merchantContactInformationService = merchantContactInformationService;
    }

    @PostMapping
    public ResponseEntity<MerchantContactInformationDTO> createMerchant(@RequestBody MerchantContactInformationDTO merchantContactInformationDTO) {
        try {
            MerchantContactInformationDTO created = merchantContactInformationService.save(merchantContactInformationDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping
    public ResponseEntity<MerchantContactInformationDTO> updateMerchant(@RequestBody MerchantContactInformationDTO merchantContactInformationDTO) {
        if (merchantContactInformationDTO.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            MerchantContactInformationDTO updated = merchantContactInformationService.update(merchantContactInformationDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
