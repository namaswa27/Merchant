package org.merchantapp.merchants.entity;


import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.io.Serializable;
import java.util.Objects;


@Entity
@Table(name = "merchants")
public class Merchant implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @jakarta.persistence.Column(nullable = false)
    @JdbcTypeCode(SqlTypes.BIGINT)
    private Long id;

    @Column(name = "business_name")
    private String businessName;

    @Column(name = "business_type")
    private String business_type;

    @Column(name ="tax_id")
    private int taxId;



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

    public String getBusiness_type() {
        return business_type;
    }

    public void setBusiness_type(String business_type) {
        this.business_type = business_type;
    }

    public int getTaxId() {
        return taxId;
    }

    public void setTaxId(int taxId) {
        this.taxId = taxId;
    }

    @Override
    public String toString() {
        return "Merchant{" +
                "id=" + id +
                ", businessName='" + businessName + '\'' +
                ", business_type='" + business_type + '\'' +
                ", taxId=" + taxId +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Merchant merchant = (Merchant) o;
        return taxId == merchant.taxId && Objects.equals(id, merchant.id) && Objects.equals(businessName, merchant.businessName) && Objects.equals(business_type, merchant.business_type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, businessName, business_type, taxId);
    }
}
