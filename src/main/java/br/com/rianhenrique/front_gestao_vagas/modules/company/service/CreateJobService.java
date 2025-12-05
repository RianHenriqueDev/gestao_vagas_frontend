package br.com.rianhenrique.front_gestao_vagas.modules.company.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;
import org.springframework.web.client.RestTemplate;

import br.com.rianhenrique.front_gestao_vagas.modules.company.dto.CreateJobsDTO;

@Service
public class CreateJobService {

    @Value("${address.backend.host}")
    private String hostAddress;
    

    public String execute(CreateJobsDTO createJobsDTO, String token) {

        RestTemplate rt = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        

        HttpEntity<CreateJobsDTO> request = new HttpEntity<CreateJobsDTO>(createJobsDTO,headers);

        try {
        var result = rt.postForObject(hostAddress.concat("/company/job/"), request, String.class);

        return result;

 } catch (Unauthorized e) {
       throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED);
    }
    }

}
