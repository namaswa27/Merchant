package org.merchantapp.merchants.repository;


import org.merchantapp.merchants.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchatRepository extends JpaRepository<Merchant,Long> {
}
