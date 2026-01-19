package org.merchantapp.merchants.service;

import org.merchantapp.merchants.service.dto.MerchantAddressDTO;
import org.merchantapp.merchants.service.dto.MerchantDTO;

public interface MerchantAddressService {

    MerchantAddressDTO save (MerchantAddressDTO maDTO);

    MerchantAddressDTO update (MerchantAddressDTO maDTO);

    ;

    MerchantAddressDTO partialUpdate(Long id, MerchantAddressDTO merchantAddressDTO);

    MerchantAddressDTO findOne (Long id);

    MerchantAddressDTO findAll ();

    void delete (Long id);

}
