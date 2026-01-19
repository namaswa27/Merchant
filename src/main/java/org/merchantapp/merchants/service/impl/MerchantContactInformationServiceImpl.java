package org.merchantapp.merchants.service.impl;

import org.merchantapp.merchants.entity.Merchant;
import org.merchantapp.merchants.entity.MerchantAddress;
import org.merchantapp.merchants.entity.MerchantContactInformation;
import org.merchantapp.merchants.repository.MerchantContactInformationRepository;
import org.merchantapp.merchants.repository.MerchantRepository;
import org.merchantapp.merchants.service.MerchantContactInformationService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MerchantContactInformationServiceImpl implements MerchantContactInformationService {

     private  final MerchantRepository merchantRepository;

    private final  MerchantContactInformationRepository merchantContactInformationRepository;
    public MerchantContactInformationServiceImpl(MerchantRepository merchantRepository, MerchantContactInformationRepository merchantContactInformationRepository) {
        this.merchantRepository = merchantRepository;
        this.merchantContactInformationRepository = merchantContactInformationRepository;
    }

    public MerchantContactInformationDTO save(MerchantContactInformationDTO contactDTO) {
        // Create new entity
        MerchantContactInformation contact = new MerchantContactInformation();

        // Map fields from DTO to entity
        contact.setContactEmail(contactDTO.getContactEmail());
        contact.setContactNumber(contactDTO.getContactNumber());
        contact.setWebsite(contactDTO.getWebsite());
        contact.setContactType(contactDTO.getContactType()); // e.g., "primary", "billing", "support"

        // If this contact belongs to a merchant, set the relationship
        if (contactDTO.getMerchantId() != null) {
            Merchant merchant = merchantRepository.findById(contactDTO.getMerchantId())
                    .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + contactDTO.getMerchantId()));
            contact.setMerchant(merchant);
        }

        // Save to database
        contact = merchantContactInformationRepository.save(contact);

        // Convert saved entity back to DTO and return
        return mapToDTO(contact);
    }

    // Helper method to map entity to DTO
    private MerchantContactInformationDTO mapToDTO(MerchantContactInformation contact) {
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
    @Override
    public MerchantContactInformationDTO update(MerchantContactInformationDTO mciDTO) {
        // Find the existing contact information
        MerchantContactInformation contact = merchantContactInformationRepository.findById(mciDTO.getId())
                .orElseThrow(() -> new RuntimeException("Merchant Contact Information not found with id: " + mciDTO.getId()));

        // Update all fields
        contact.setContactEmail(mciDTO.getContactEmail());
        contact.setContactNumber(mciDTO.getContactNumber());
        contact.setWebsite(mciDTO.getWebsite());
        contact.setContactType(mciDTO.getContactType());

        // Update merchant relationship if merchantId is provided and different
        if (mciDTO.getMerchantId() != null) {
            // Only update if the merchant reference has changed
            if (contact.getMerchant() == null ||
                    !contact.getMerchant().getId().equals(mciDTO.getMerchantId())) {

                Merchant merchant = merchantRepository.findById(mciDTO.getMerchantId())
                        .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + mciDTO.getMerchantId()));
                contact.setMerchant(merchant);
            }
        }

        // Save the updated contact information
        contact = merchantContactInformationRepository.save(contact);

        // Convert back to DTO and return
        return mapToDTO(contact);
    }

    @Override
    public MerchantContactInformationDTO partialUpdate(MerchantContactInformationDTO mciDTO, Long id) {

        MerchantContactInformation merchantContactInformation = merchantContactInformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MerchantContactInformation not found with id: " + id));

        if(mciDTO.getContactNumber() !=null){
            merchantContactInformation.setContactNumber(mciDTO.getContactNumber());
        }
        if(mciDTO.getContactEmail() != null){
            merchantContactInformation.setContactNumber(mciDTO.getContactEmail());
        }
        if (mciDTO.getWebsite() !=null){
            merchantContactInformation.setWebsite(mciDTO.getWebsite());
        }
        if(mciDTO.getContactType() !=null){

            merchantContactInformation.setContactType(mciDTO.getContactType());
        }

        merchantContactInformation = merchantContactInformationRepository.save(merchantContactInformation);
        return mapToDTO(merchantContactInformation);
    }



    @Override
    public MerchantContactInformationDTO findOne(Long id) {

        MerchantContactInformation merchantContactInformation = merchantContactInformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MerchantAddress not found with id: " + id));
        return mapToDTO(merchantContactInformation);


    }




    @Override
    public List<MerchantContactInformationDTO> findAll() {
        return  merchantContactInformationRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!merchantContactInformationRepository.existsById(id)) {
            throw new RuntimeException("Merchant not found with id: " + id);
        }
        merchantContactInformationRepository.deleteById(id);
    }


    }

