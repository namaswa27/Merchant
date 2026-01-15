package org.merchantapp.merchants.resource;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchants")
public class MerchantResources {

    @GetMapping("")
    public String getAllMerchants(){
        return "this is the list of merchants";
    }
}
