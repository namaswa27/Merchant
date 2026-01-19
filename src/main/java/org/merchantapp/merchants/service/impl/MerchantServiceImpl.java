package org.merchantapp.merchants.service.impl;

import org.merchantapp.merchants.entity.Merchant;
import org.merchantapp.merchants.entity.MerchantAddress;
import org.merchantapp.merchants.entity.MerchantContactInformation;
import org.merchantapp.merchants.repository.MerchantRepository;
import org.merchantapp.merchants.service.MerchantService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;
import org.merchantapp.merchants.service.dto.MerchantDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepo;

    public MerchantServiceImpl(MerchantRepository merchantRepo) {
        this.merchantRepo = merchantRepo;
    }

    @Override
    public MerchantDTO save(MerchantDTO merchantDTO) {
        Merchant merchant = new Merchant();
        merchant.setBusinessName(merchantDTO.getBusinessName());
        merchant.setBusinessType(merchantDTO.getBusinessType());
        merchant.setTaxId(merchantDTO.getTaxId());

        // Map and add addresses
        if (merchantDTO.getAddresses() != null && !merchantDTO.getAddresses().isEmpty()) {
            for (MerchantAddressDTO addressDTO : merchantDTO.getAddresses()) {
                MerchantAddress address = mapToAddressEntity(addressDTO);
                merchant.addAddress(address); // Use helper method to maintain bidirectional relationship
            }
        }

        // Map and add contact information
        if (merchantDTO.getContactInformation() != null && !merchantDTO.getContactInformation().isEmpty()) {
            for (MerchantContactInformationDTO contactDTO : merchantDTO.getContactInformation()) {
                MerchantContactInformation contact = mapToContactEntity(contactDTO);
                merchant.addContactInformation(contact); // Use helper method
            }
        }

        merchant = merchantRepo.save(merchant);
        return mapToDTO(merchant);
    }

    @Override
    public MerchantDTO update(MerchantDTO merchantDTO) {
        Merchant merchant = merchantRepo.findById(merchantDTO.getId())
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantDTO.getId()));

        // Update basic fields
        merchant.setBusinessName(merchantDTO.getBusinessName());
        merchant.setBusinessType(merchantDTO.getBusinessType());
        merchant.setTaxId(merchantDTO.getTaxId());

        // Clear existing relationships
        merchant.getAddresses().clear();
        merchant.getContactInformation().clear();

        // Add new addresses
        if (merchantDTO.getAddresses() != null && !merchantDTO.getAddresses().isEmpty()) {
            for (MerchantAddressDTO addressDTO : merchantDTO.getAddresses()) {
                MerchantAddress address = mapToAddressEntity(addressDTO);
                merchant.addAddress(address);
            }
        }

        // Add new contact information
        if (merchantDTO.getContactInformation() != null && !merchantDTO.getContactInformation().isEmpty()) {
            for (MerchantContactInformationDTO contactDTO : merchantDTO.getContactInformation()) {
                MerchantContactInformation contact = mapToContactEntity(contactDTO);
                merchant.addContactInformation(contact);
            }
        }

        merchant = merchantRepo.save(merchant);
        return mapToDTO(merchant);
    }

    @Override
    public MerchantDTO partialUpdate(Long id, MerchantDTO merchantDTO) {
        Merchant merchant = merchantRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + id));

        // Only update basic fields that are provided (non-null)
        if (merchantDTO.getBusinessName() != null) {
            merchant.setBusinessName(merchantDTO.getBusinessName());
        }
        if (merchantDTO.getBusinessType() != null) {
            merchant.setBusinessType(merchantDTO.getBusinessType());
        }
        if (merchantDTO.getTaxId() != null) {
            merchant.setTaxId(merchantDTO.getTaxId());
        }

        // Update addresses if provided
        if (merchantDTO.getAddresses() != null) {
            merchant.getAddresses().clear();
            for (MerchantAddressDTO addressDTO : merchantDTO.getAddresses()) {
                MerchantAddress address = mapToAddressEntity(addressDTO);
                merchant.addAddress(address);
            }
        }

        // Update contact information if provided
        if (merchantDTO.getContactInformation() != null) {
            merchant.getContactInformation().clear();
            for (MerchantContactInformationDTO contactDTO : merchantDTO.getContactInformation()) {
                MerchantContactInformation contact = mapToContactEntity(contactDTO);
                merchant.addContactInformation(contact);
            }
        }

        Merchant saved = merchantRepo.save(merchant);
        return mapToDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public MerchantDTO findOne(Long id) {
        Merchant merchant = merchantRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + id));
        return mapToDTO(merchant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MerchantDTO> findAll() {
        return merchantRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!merchantRepo.existsById(id)) {
            throw new RuntimeException("Merchant not found with id: " + id);
        }
        merchantRepo.deleteById(id);
    }

    // ==================== Mapping Helper Methods ====================

    /**
     * Map Merchant entity to MerchantDTO (including relationships)
     */
    private MerchantDTO mapToDTO(Merchant merchant) {
        MerchantDTO dto = new MerchantDTO();
        dto.setId(merchant.getId());
        dto.setBusinessName(merchant.getBusinessName());
        dto.setBusinessType(merchant.getBusinessType());
        dto.setTaxId(merchant.getTaxId());

        // Map addresses
        if (merchant.getAddresses() != null) {
            List<MerchantAddressDTO> addressDTOs = merchant.getAddresses()
                    .stream()
                    .map(this::mapToAddressDTO)
                    .collect(Collectors.toList());
            dto.setAddresses(addressDTOs);
        }

        // Map contact information
        if (merchant.getContactInformation() != null) {
            List<MerchantContactInformationDTO> contactDTOs = merchant.getContactInformation()
                    .stream()
                    .map(this::mapToContactDTO)
                    .collect(Collectors.toList());
            dto.setContactInformation(contactDTOs);
        }

        return dto;
    }

    /**
     * Map MerchantAddressDTO to MerchantAddress entity
     */
    private MerchantAddress mapToAddressEntity(MerchantAddressDTO dto) {
        MerchantAddress address = new MerchantAddress();
        address.setId(dto.getId());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setZipCode(dto.getZipCode());
        address.setCountry(dto.getCountry());
        address.setStreetAddress(dto.getStreetAddress());
        return address;
    }

    /**
     * Map MerchantAddress entity to MerchantAddressDTO
     */
    private MerchantAddressDTO mapToAddressDTO(MerchantAddress address) {
        MerchantAddressDTO dto = new MerchantAddressDTO();
        dto.setId(address.getId());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setZipCode(address.getZipCode());
        dto.setCountry(address.getCountry());
        dto.setStreetAddress(address.getStreetAddress());
        if (address.getMerchant() != null) {
            dto.setMerchantId(address.getMerchant().getId());
        }
        return dto;
    }

    /**
     * Map MerchantContactInformationDTO to MerchantContactInformation entity
     */
    private MerchantContactInformation mapToContactEntity(MerchantContactInformationDTO dto) {
        MerchantContactInformation contact = new MerchantContactInformation();
        contact.setId(dto.getId());
        contact.setContactEmail(dto.getContactEmail());
        contact.setContactNumber(dto.getContactNumber());
        contact.setWebsite(dto.getWebsite());
        contact.setContactType(dto.getContactType());
        return contact;
    }

    /**
     * Map MerchantContactInformation entity to MerchantContactInformationDTO
     */
    private MerchantContactInformationDTO mapToContactDTO(MerchantContactInformation contact) {
        MerchantContactInformationDTO dto = new MerchantContactInformationDTO();
        dto.setId(contact.getId());
        dto.setContactEmail(contact.getContactEmail());
        dto.setContactNumber(contact.getContactNumber());
        dto.setWebsite(contact.getWebsite());
        dto.setContactType(contact.getContactType());
        if (contact.getMerchant() != null) {
            dto.setMerchantId(contact.getMerchant().getId());
        }
        return dto;
    }
}