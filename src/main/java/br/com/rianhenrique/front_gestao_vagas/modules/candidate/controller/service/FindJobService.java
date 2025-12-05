package br.com.rianhenrique.front_gestao_vagas.modules.candidate.controller.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.client.RestTemplate;

import br.com.rianhenrique.front_gestao_vagas.modules.candidate.dto.JobDTO;

@Service
public class FindJobService {
    
     @Value("${address.backend.host}")
    private String hostAddress;

    public List<JobDTO> execute(String token, String filter) {
          RestTemplate rest = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Map<String,String>> request = new HttpEntity<>(headers);

        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(hostAddress.concat("/candidate/job")).queryParam("filter",filter);

    // Ele vai fazer exatamente o seguinte: http://localhost:8080/candidate/job?filter=VALORSTRING

    ParameterizedTypeReference<List<JobDTO>> responseType = new ParameterizedTypeReference<List<JobDTO>>(){};

       try {
         var result = rest.exchange(builder.toUriString(), HttpMethod.GET,request,responseType);

        return result.getBody();
       } catch (Unauthorized e) {
        throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED);
       }
    }
    
}
