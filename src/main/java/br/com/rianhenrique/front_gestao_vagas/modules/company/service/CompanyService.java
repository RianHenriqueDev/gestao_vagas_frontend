package br.com.rianhenrique.front_gestao_vagas.modules.company.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.rianhenrique.front_gestao_vagas.modules.company.dto.TokenCompanyDTO;

@Service
public class CompanyService {

    @Value("${address.backend.host}")
    private String hostAddress;
    

    public TokenCompanyDTO execute(String username, String password) {

        RestTemplate rt = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String,String> map = new HashMap<>();

        map.put("username", username);
        map.put("password", password);

        HttpEntity<Map<String,String>> request = new HttpEntity<>(map,headers);

        var token = rt.postForObject(hostAddress.concat("/company/auth"), request, TokenCompanyDTO.class);
        System.out.println(token);
        return token;

    }
}
