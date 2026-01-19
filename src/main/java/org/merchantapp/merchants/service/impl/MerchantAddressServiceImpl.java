package org.merchantapp.merchants.service.impl;

import org.merchantapp.merchants.entity.Merchant;
import org.merchantapp.merchants.entity.MerchantAddress;
import org.merchantapp.merchants.repository.MerchantAddressRepository;
import org.merchantapp.merchants.service.MerchantAddressService;
import org.merchantapp.merchants.service.dto.MerchantAddressDTO;

public class MerchantAddressServiceImpl implements MerchantAddressService {

     private final MerchantAddressRepository merchantAddressRepository;

    public MerchantAddressServiceImpl(MerchantAddressRepository merchantAddressRepository) {
        this.merchantAddressRepository = merchantAddressRepository;


    }

    @Override
    public MerchantAddressDTO save(MerchantAddressDTO maDTO) {

        MerchantAddress merchant = new MerchantAddress();

        merchant.setId(maDTO.getId());
        merchant.setCity(maDTO.getCity());
        merchant.setStreetAddress(maDTO.getStreetAddress());
        merchant.setCountry(maDTO.getCountry());
       merchant.setZipCode(maDTO.getZipCode());



        return maDTO;
    }

    @Override
    public MerchantAddressDTO update(MerchantAddressDTO maDTO) {
        return null;
    }

    @Override
    public MerchantAddressDTO partialUpdate(MerchantAddressDTO maDTO) {
        return null;
    }

    @Override
    public MerchantAddressDTO findOne(Long id) {
        return null;
    }

    @Override
    public MerchantAddressDTO findAll() {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
