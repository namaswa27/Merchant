package org.merchantapp.merchants.service.dto;

public class MerchantContactInformationDTO {
    private Long id;
    private String contactEmail;
    private String contactNumber; // Changed from int to String
    private String website;
    private String contactType;
    private Long merchantId; // Reference to parent merchant

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getContactType() {
        return contactType;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    @Override
    public String toString() {
        return "MerchantContactInformationDTO{" +
                "id=" + id +
                ", contactEmail='" + contactEmail + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", website='" + website + '\'' +
                ", contactType='" + contactType + '\'' +
                ", merchantId=" + merchantId +
                '}';
    }
}