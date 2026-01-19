package org.merchantapp.merchants.repository;

import org.merchantapp.merchants.entity.MerchantAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.nio.file.LinkOption;

@Repository
public interface MerchantAddressRepository extends JpaRepository<MerchantAddress, Long> {
}
