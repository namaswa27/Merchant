package org.merchantapp.merchants.resource;

import org.merchantapp.merchants.service.MerchantAddressService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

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

    @PutMapping
    public ResponseEntity<MerchantAddressDTO> updateMerchantAddress(@RequestBody MerchantAddressDTO merchantAddressDTO) {
        if (merchantAddressDTO.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            MerchantAddressDTO updated = merchantAddressService.update(merchantAddressDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }


    @PatchMapping("/{id}")
    public ResponseEntity<MerchantAddressDTO> partialUpdateMerchantAddress(@PathVariable Long id, @RequestBody MerchantAddressDTO merchantAddressDTO) {
        try {
            MerchantAddressDTO updated = merchantAddressService.partialUpdate(id, merchantAddressDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<MerchantAddressDTO>> getAllMerchantAddress() {
        try {
            List<MerchantAddressDTO> merchantAddress = Collections.singletonList(merchantAddressService.findAll());
            return ResponseEntity.ok(merchantAddress);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantAddressDTO> getMerchantAddressById(@PathVariable Long id) {
        try {
            MerchantAddressDTO merchant = merchantAddressService.findOne(id);
            return ResponseEntity.ok(merchant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMerchantAddress(@PathVariable Long id) {
        try {
            merchantAddressService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}