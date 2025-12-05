package br.com.rianhenrique.front_gestao_vagas.modules.candidate.controller.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import br.com.rianhenrique.front_gestao_vagas.modules.candidate.dto.CreateCandidateDTO;

@Service
public class CreateCandidateService {

       @Value("${address.backend.host}")
    private String hostAddress;
    
    public void execute(CreateCandidateDTO candidateDTO) {

        RestTemplate rt = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateCandidateDTO> request = new HttpEntity<>(candidateDTO,headers);

        var result = rt.postForObject(hostAddress.concat("/candidate/"), request, String.class);
        System.out.println(result);

    
    }
}
