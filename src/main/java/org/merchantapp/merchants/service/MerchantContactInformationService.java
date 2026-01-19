package org.merchantapp.merchants.service;

import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;

public interface MerchantContactInformationService {

    MerchantContactInformationDTO save(MerchantContactInformationDTO mciDTO);

    MerchantContactInformationDTO update (MerchantContactInformationDTO mciDTO);

    MerchantContactInformationDTO partialUpdate (MerchantContactInformationDTO mciDTO);

    MerchantContactInformationDTO findOne (Long id);

    MerchantContactInformationDTO findAll ();

    void delete (Long id);
}
