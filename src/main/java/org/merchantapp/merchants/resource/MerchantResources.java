package org.merchantapp.merchants.resource;

import org.merchantapp.merchants.service.MerchantService;
import org.merchantapp.merchants.service.dto.MerchantDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
public class MerchantResources {

    private final MerchantService merchantService;

    public MerchantResources(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    /**
     * POST /api/merchants : Create a new merchant
     */
    @PostMapping
    public ResponseEntity<MerchantDTO> createMerchant(@RequestBody MerchantDTO merchantDTO) {
        try {
            MerchantDTO created = merchantService.save(merchantDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * PUT /api/merchants : Update an existing merchant
     */
    @PutMapping
    public ResponseEntity<MerchantDTO> updateMerchant(@RequestBody MerchantDTO merchantDTO) {
        if (merchantDTO.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            MerchantDTO updated = merchantService.update(merchantDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * PATCH /api/merchants/{id} : Partial update of a merchant
     */
    @PatchMapping("/{id}")
    public ResponseEntity<MerchantDTO> partialUpdateMerchant(
            @PathVariable Long id,
            @RequestBody MerchantDTO merchantDTO) {
        try {
            MerchantDTO updated = merchantService.partialUpdate(id, merchantDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/merchants : Get all merchants
     */
    @GetMapping
    public ResponseEntity<List<MerchantDTO>> getAllMerchants() {
        try {
            List<MerchantDTO> merchants = merchantService.findAll();
            return ResponseEntity.ok(merchants);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /api/merchants/{id} : Get a merchant by id
     */
    @GetMapping("/{id}")
    public ResponseEntity<MerchantDTO> getMerchantById(@PathVariable Long id) {
        try {
            MerchantDTO merchant = merchantService.findOne(id);
            return ResponseEntity.ok(merchant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * DELETE /api/merchants/{id} : Delete a merchant by id
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMerchant(@PathVariable Long id) {
        try {
            merchantService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}