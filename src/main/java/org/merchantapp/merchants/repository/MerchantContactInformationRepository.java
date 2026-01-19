package org.merchantapp.merchants.repository;

import org.merchantapp.merchants.entity.MerchantContactInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantContactInformationRepository extends JpaRepository<MerchantContactInformation,Long> {
}
