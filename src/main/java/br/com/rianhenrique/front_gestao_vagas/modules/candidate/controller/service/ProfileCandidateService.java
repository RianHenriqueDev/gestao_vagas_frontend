package br.com.rianhenrique.front_gestao_vagas.modules.candidate.controller.service;



import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;

import br.com.rianhenrique.front_gestao_vagas.modules.candidate.dto.ProfileUserDTO;

@Service
public class ProfileCandidateService {

       @Value("${address.backend.host}")
    private String hostAddress;
    

    public ProfileUserDTO execute(String token) {
        RestTemplate rest = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Map<String,String>> request = new HttpEntity<>(headers);

       try {
         var result = rest.exchange(hostAddress.concat("/candidate/"), HttpMethod.GET,request,ProfileUserDTO.class);
        return result.getBody();
       } catch (Unauthorized e) {
        throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED);
       }
    }

    
}
