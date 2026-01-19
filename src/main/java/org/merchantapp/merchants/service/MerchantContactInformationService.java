package org.merchantapp.merchants.service;

import org.merchantapp.merchants.service.dto.MerchantContactInformationDTO;

import java.util.List;

public interface MerchantContactInformationService {

    MerchantContactInformationDTO save(MerchantContactInformationDTO mciDTO);

    MerchantContactInformationDTO update (MerchantContactInformationDTO mciDTO);

    MerchantContactInformationDTO partialUpdate (MerchantContactInformationDTO mciDTO,Long id);



    MerchantContactInformationDTO findOne (Long id);

    List<MerchantContactInformationDTO> findAll ();

    void delete (Long id);
}
