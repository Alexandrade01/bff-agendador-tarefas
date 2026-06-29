package com.alexandre.bffagendador_tarefas.controller;


import com.alexandre.bffagendador_tarefas.business.TarefasService;
import com.alexandre.bffagendador_tarefas.business.dto.in.TarefasDTORequest;
import com.alexandre.bffagendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.alexandre.bffagendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.alexandre.bffagendador_tarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas",description = "Cadastra tarefas de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(
        summary = "Criar nova tarefa",
        description = "Cadastra uma nova tarefa para o usuário com data e hora de execução programada"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Tarefa criada com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TarefasDTOResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos fornecidos",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<TarefasDTOResponse> gravarTarefa(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados da nova tarefa a ser criada",
                required = true,
                content = @Content(schema = @Schema(implementation = TarefasDTORequest.class))
            )
            @RequestBody TarefasDTORequest dto,
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));

    }

    @GetMapping("/eventos")
    @Operation(
        summary = "Buscar tarefas por período",
        description = "Retorna todas as tarefas agendadas dentro de um intervalo de datas especificado"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de tarefas encontradas com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TarefasDTOResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Parâmetros de data inválidos",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasAgendadasPorPeriodo(
            @Parameter(description = "Data e hora inicial do período", required = true, example = "2026-06-28T10:00:00")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @Parameter(description = "Data e hora final do período", required = true, example = "2026-06-28T18:00:00")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token

    ) {
        return ResponseEntity.ok(tarefasService.buscaTarefasAgendadasPorPeriodo(dataInicial, dataFinal,token));
    }

    @GetMapping
    @Operation(
        summary = "Listar todas as tarefas do usuário",
        description = "Retorna a lista completa de tarefas associadas ao e-mail do usuário autenticado"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de tarefas retornada com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TarefasDTOResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "403",
            description = "E-mail não encontrado ou acesso negado",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasPorEmail(
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.buscaTarefasPorEmail(token));
    }

    @DeleteMapping
    @Operation(
        summary = "Excluir tarefa por ID",
        description = "Remove permanentemente uma tarefa identificada pelo seu ID único"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Tarefa excluída com sucesso",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Tarefa não encontrada para o ID informado",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<Void> deletaTarefaPorId(
            @Parameter(description = "ID único da tarefa a ser excluída", required = true, example = "507f1f77bcf86cd799439011")
            @RequestParam("id") String id,
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token) {

        tarefasService.deletaTarefaPorId(id,token);

        return ResponseEntity.ok().build();

    }

    @PatchMapping
    @Operation(
        summary = "Atualizar status de notificação",
        description = "Altera o status de notificação de uma tarefa específica (PENDENTE, NOTIFICADO, etc.)"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Status atualizado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TarefasDTOResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Tarefa não encontrada para o ID informado",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<TarefasDTOResponse> alteraStatusNotificacao(
            @Parameter(description = "Novo status de notificação", required = true, example = "NOTIFICADO")
            @RequestParam("status") StatusNotificacaoEnum status,
            @Parameter(description = "ID único da tarefa", required = true, example = "507f1f77bcf86cd799439011")
            @RequestParam("id") String id,
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token){

        return ResponseEntity.ok(tarefasService.alteraStatus(status,id,token));
    }

    @PutMapping
    @Operation(
        summary = "Atualizar tarefa completa",
        description = "Substitui integralmente os dados de uma tarefa existente identificada pelo seu ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Tarefa atualizada com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TarefasDTOResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos fornecidos",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Tarefa não encontrada para o ID informado",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erro interno do servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<TarefasDTOResponse> updateTarefas(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Novos dados da tarefa",
                required = true,
                content = @Content(schema = @Schema(implementation = TarefasDTORequest.class))
            )
            @RequestBody TarefasDTORequest dto,
            @Parameter(description = "ID único da tarefa a ser atualizada", required = true, example = "507f1f77bcf86cd799439011")
            @RequestParam("id") String id,
            @Parameter(description = "Token JWT de autenticação (opcional)", example = "Bearer eyJhbGc...")
            @RequestHeader(name = "Authorization",required = false) String token){

        return ResponseEntity.ok(tarefasService.updateTarefas(dto,id,token));

    }


}
