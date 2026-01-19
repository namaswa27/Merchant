package org.merchantapp.merchants.service;

import org.merchantapp.merchants.entity.Merchant;
import org.merchantapp.merchants.service.dto.MerchantDTO;

import java.util.List;

public interface MerchantService {

    MerchantDTO save (MerchantDTO merchantDTO);

    MerchantDTO update (MerchantDTO merchantDTO);

    MerchantDTO partialUpdate (Long id,MerchantDTO merchantDTO);

    MerchantDTO findOne (Long id);



    List<MerchantDTO> findAll ();

    void delete (Long id);

}
