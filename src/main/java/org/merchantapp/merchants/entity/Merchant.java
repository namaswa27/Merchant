package org.merchantapp.merchants.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "merchants")
public class Merchant implements Serializable {

    private static final long serialVersionUID = 1L;



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @Column(name = "business_name")
    private String businessName;

    @Column(name = "business_type")
    private String businessType;

    @Column(name = "tax_id")
    private String taxId;

    // One Merchant can have multiple addresses
    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MerchantAddress> addresses = new ArrayList<>();

    // One Merchant can have multiple contact information
    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MerchantContactInformation> contactInformation = new ArrayList<>();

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

    public List<MerchantAddress> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<MerchantAddress> addresses) {
        this.addresses = addresses;
    }

    public List<MerchantContactInformation> getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(List<MerchantContactInformation> contactInformation) {
        this.contactInformation = contactInformation;
    }

    // Helper methods for bidirectional relationships
    public void addAddress(MerchantAddress address) {
        addresses.add(address);
        address.setMerchant(this);
    }

    public void removeAddress(MerchantAddress address) {
        addresses.remove(address);
        address.setMerchant(null);
    }

    public void addContactInformation(MerchantContactInformation contact) {
        contactInformation.add(contact);
        contact.setMerchant(this);
    }

    public void removeContactInformation(MerchantContactInformation contact) {
        contactInformation.remove(contact);
        contact.setMerchant(null);
    }

    @Override
    public String toString() {
        return "Merchant{" +
                "id=" + id +
                ", businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", taxId='" + taxId + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Merchant merchant = (Merchant) o;
        return Objects.equals(id, merchant.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}