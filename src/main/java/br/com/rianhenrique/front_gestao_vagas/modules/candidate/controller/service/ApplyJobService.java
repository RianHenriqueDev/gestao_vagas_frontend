package br.com.rianhenrique.front_gestao_vagas.modules.candidate.controller.service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;

@Service
public class ApplyJobService {

     @Value("${address.backend.host}")
    private String hostAddress;

    public String execute(String token, UUID idJob) {
          RestTemplate rest = new RestTemplate();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);


        HttpEntity<UUID> req = new HttpEntity<>(idJob,headers);

    try {
         var result = rest.postForObject(hostAddress.concat("/candidate/job/apply"), req, String.class);

        System.out.println(result);
        
        return result;
    } catch (Unauthorized e) {
       throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED);
    }
    }
    
}
