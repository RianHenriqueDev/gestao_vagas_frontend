package br.com.rianhenrique.front_gestao_vagas.modules.candidate.dto;

import java.util.List;

import lombok.Data;

@Data
public class Token {

    private String accessToken;
    private Long expiresIn;
    private List<String> roles;


}
