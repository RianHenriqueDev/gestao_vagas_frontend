package br.com.rianhenrique.front_gestao_vagas.modules.candidate.controller.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.rianhenrique.front_gestao_vagas.modules.candidate.dto.Token;

@Service
public class CandidateService {
    
       @Value("${address.backend.host}")
    private String hostAddress;

 // Classe que controla/recebe os dados do backend RestAPI

    public Token login(String username, String password) {
        RestTemplate rest = new RestTemplate();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String,String> data = new HashMap();

        data.put("username", username);
        data.put("password", password);

        HttpEntity<Map<String,String>> req = new HttpEntity<>(data,headers);

        var result = rest.postForObject(hostAddress.concat("/candidate/auth"), req, Token.class);

        System.out.println(result);
        
        return result;
    }
}
