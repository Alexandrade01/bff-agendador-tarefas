package com.alexandre.bffagendador_tarefas.business.dto.in;


import com.alexandre.bffagendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TarefasDTORequest {

    @Schema(description = "Título da tarefa", example = "Reunião com cliente", required = true)
    private String nomeTarefa;

    @Schema(description = "Descrição detalhada da tarefa", example = "Discutir projeto X")
    private String descricao;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(description = "Data e hora de execução", example = "2026-06-28T14:30:00", required = true)
    private LocalDateTime dataEvento;

}
