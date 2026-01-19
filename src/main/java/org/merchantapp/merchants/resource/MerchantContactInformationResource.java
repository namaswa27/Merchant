package org.merchantapp.merchants.resource;

import org.merchantapp.merchants.service.MerchantContactInformationService;
import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;
import org.merchantapp.merchants.service.dto.MerchantDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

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

    @PatchMapping("/{id}")
    public ResponseEntity<MerchantContactInformationDTO> partialUpdateMerchant(
            @PathVariable Long id,
            @RequestBody MerchantContactInformationDTO merchantContactInformationDTO) {
        try {
            MerchantContactInformationDTO updated = merchantContactInformationService.partialUpdate(merchantContactInformationDTO, id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }


    }


    @GetMapping
    public ResponseEntity<List<MerchantContactInformationDTO>> getAllMerchantsContactInformation() {
        try {
            List<MerchantContactInformationDTO> merchants = merchantContactInformationService.findAll();
            return ResponseEntity.ok(merchants);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantContactInformationDTO> getMerchantContactInformationById(@PathVariable Long id) {
        try {
            MerchantContactInformationDTO merchantContactInformationDTO = merchantContactInformationService.findOne(id);
            return ResponseEntity.ok(merchantContactInformationDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteMerchantContactInformation(@PathVariable Long id) {
        try {
            merchantContactInformationService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
