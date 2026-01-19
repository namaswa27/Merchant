package org.merchantapp.merchants.service.impl;

import org.merchantapp.merchants.entity.Merchant;
import org.merchantapp.merchants.entity.MerchantAddress;
import org.merchantapp.merchants.repository.MerchantAddressRepository;
import org.merchantapp.merchants.repository.MerchantRepository;
import org.merchantapp.merchants.service.MerchantAddressService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class MerchantAddressServiceImplementation implements MerchantAddressService {

    private final MerchantAddressRepository merchantAddressRepository;

    private final MerchantRepository merchantRepository;

    public MerchantAddressServiceImplementation(MerchantAddressRepository merchantAddressRepository, MerchantRepository merchantRepository) {
        this.merchantAddressRepository = merchantAddressRepository;
        this.merchantRepository = merchantRepository;
    }

    public MerchantAddressDTO save(MerchantAddressDTO addressDTO) {
        // Create new entity
        MerchantAddress address = new MerchantAddress();

        // Map basic address fields from DTO to entity
        address.setCity(addressDTO.getCity());
        address.setStreetAddress(addressDTO.getStreetAddress());
        address.setCountry(addressDTO.getCountry());
        address.setZipCode(addressDTO.getZipCode());
        address.setState(address.getState());

        // If this address belongs to a merchant, set the relationship
        if (addressDTO.getMerchantId() != null) {
            Merchant merchant = merchantRepository.findById(addressDTO.getMerchantId())
                    .orElseThrow(() -> new RuntimeException("Merchant not found"));
            address.setMerchant(merchant);
        }

        // Save to database
        address = merchantAddressRepository.save(address);

        // Convert saved entity back to DTO and return
        return mapToDTO(address);
    }

    // Helper method to map entity to DTO
    private MerchantAddressDTO mapToDTO(MerchantAddress address) {
        MerchantAddressDTO dto = new MerchantAddressDTO();
        dto.setId(address.getId());
        dto.setCity(address.getCity());
        dto.setStreetAddress(address.getStreetAddress());
        dto.setCountry(address.getCountry());
        dto.setZipCode(address.getZipCode());
        dto.setState(address.getState());

        if (address.getMerchant() != null) {
            dto.setMerchantId(address.getMerchant().getId());
        }

        return dto;
    }

    @Override


    public MerchantAddressDTO update(MerchantAddressDTO addressDTO) {
        // Find the existing address
        MerchantAddress address = merchantAddressRepository.findById(addressDTO.getId())
                .orElseThrow(() -> new RuntimeException("Merchant Address not found with id: " + addressDTO.getId()));

        // Update basic fields
        address.setCity(addressDTO.getCity());
        address.setStreetAddress(addressDTO.getStreetAddress());
        address.setCountry(addressDTO.getCountry());
        address.setZipCode(addressDTO.getZipCode());

        // Update merchant relationship if merchantId is provided and different
        if (addressDTO.getMerchantId() != null) {
            // Only update if the merchant reference has changed
            if (address.getMerchant() == null ||
                    !address.getMerchant().getId().equals(addressDTO.getMerchantId())) {

                Merchant merchant = merchantRepository.findById(addressDTO.getMerchantId())
                        .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + addressDTO.getMerchantId()));
                address.setMerchant(merchant);
            }
        }

        // Save the updated address
        address = merchantAddressRepository.save(address);

        // Convert back to DTO and return
        return mapToDTO(address);
    }

    @Override
    public MerchantAddressDTO partialUpdate(Long id, MerchantAddressDTO merchantAddressDTO) {
        MerchantAddress merchantAddress = merchantAddressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + id));

        // Only update basic fields that are provided (non-null)
        if (merchantAddressDTO.getCity() != null) {
            merchantAddress.setCity(merchantAddressDTO.getCity());
        }
        if (merchantAddressDTO.getStreetAddress() != null) {
            merchantAddress.setStreetAddress(merchantAddressDTO.getStreetAddress());
        }
        if (merchantAddressDTO.getCountry() != null) {
            merchantAddress.setCountry(merchantAddressDTO.getCountry());
        }

        if (merchantAddressDTO.getZipCode() != null) {
            merchantAddress.setZipCode(merchantAddressDTO.getZipCode());

        }

        if(merchantAddressDTO.getState() != null){
            merchantAddress.setState(merchantAddressDTO.getState());

        }
        merchantAddress = merchantAddressRepository.save(merchantAddress);
        return mapToDTO(merchantAddress);
    }

    @Override
    public MerchantAddressDTO findOne(Long id) {
        MerchantAddress merchantAddress = merchantAddressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MerchantAddress not found with id: " + id));
        return mapToDTO(merchantAddress);

    }

    @Override
    public MerchantAddressDTO findAll() {
        return (MerchantAddressDTO) merchantAddressRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public void delete(Long id) {
        if (!merchantAddressRepository.existsById(id)) {
            throw new RuntimeException("Merchant not found with id: " + id);
        }
        merchantAddressRepository.deleteById(id);
    }
}

// Helper method to map entity to DTO





