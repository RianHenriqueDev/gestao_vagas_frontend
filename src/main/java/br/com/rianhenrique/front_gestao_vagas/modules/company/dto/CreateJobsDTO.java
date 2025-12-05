package br.com.rianhenrique.front_gestao_vagas.modules.company.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class CreateJobsDTO {
    
    private UUID id;
    private String level;
    private String benefits;
    private String description;

}
