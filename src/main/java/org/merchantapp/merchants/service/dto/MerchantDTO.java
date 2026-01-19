package org.merchantapp.merchants.service.dto;

import java.util.ArrayList;
import java.util.List;

public class MerchantDTO {
    private Long id;
    private String businessName;
    private String businessType;
    private String taxId;

    // Collections for related entities
    private List<MerchantAddressDTO> addresses = new ArrayList<>();
    private List<MerchantContactInformationDTO> contactInformation = new ArrayList<>();

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public List<MerchantAddressDTO> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<MerchantAddressDTO> addresses) {
        this.addresses = addresses;
    }

    public List<MerchantContactInformationDTO> getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(List<MerchantContactInformationDTO> contactInformation) {
        this.contactInformation = contactInformation;
    }

    @Override
    public String toString() {
        return "MerchantDTO{" +
                "id=" + id +
                ", businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", taxId='" + taxId + '\'' +
                ", addresses=" + addresses +
                ", contactInformation=" + contactInformation +
                '}';
    }
}