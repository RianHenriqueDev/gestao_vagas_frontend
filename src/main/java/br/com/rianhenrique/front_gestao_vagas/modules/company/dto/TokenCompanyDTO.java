package br.com.rianhenrique.front_gestao_vagas.modules.company.dto;

import java.util.List;

import lombok.Data;

@Data
public class TokenCompanyDTO {
    
    private Long expiresIn;
    private String accessToken;
    private List<String> roles;
}
