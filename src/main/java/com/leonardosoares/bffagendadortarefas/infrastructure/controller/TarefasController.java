package com.leonardosoares.bffagendadortarefas.infrastructure.controller;

import com.leonardosoares.bffagendadortarefas.business.TarefasService;
import com.leonardosoares.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.leonardosoares.bffagendadortarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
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
@Tag(name = "Tarefas", description = "Cadastra tarefas de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "Salvar Tarefas de Usuários", description = "Cria uma nova tarefa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTOResponse> gravarTarefas(@RequestBody TarefasDTORequest dto,
                                                            @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Busca lista de tarefas por email de usuário", description = "Busca tarefas cadastradas por periodo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<List<TarefasDTOResponse>> buscarTarefasPorEmail(@RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasPorEmail(token));
    }

    @GetMapping
    @Operation(summary = "Busca tarefas por Periodo", description = "Busca tarefas cadastradas por periodo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<List<TarefasDTOResponse>> buscarTarefasPorPeriodo(
                                                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim,
                                                                    @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasPorPeriodo(dataInicio, dataFim, token));
    }

    @PutMapping
    @Operation(summary = "Altera dados de tarefas", description = "Altera dados de tarefas cadastradas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas alteradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTOResponse> updateTarefa(@RequestParam("id") String id,
                                                           @RequestBody TarefasDTORequest dto,
                                                           @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.updateTarefa(id, dto, token));
    }

    @DeleteMapping
    @Operation(summary = "Deleta tarefas por Id", description = "Deleta tarefas cadastadas por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas deletadas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<Void> deletarTarefa(@RequestParam("id") String id,
                                              @RequestHeader(value = "Authorization", required = false) String token) {

        tarefasService.deletarTarefa(id, token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status de tarefas", description = "Altera status das tarefas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status da tarefa alterado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTOResponse> alteraStatus(@RequestParam("id") String id,
                                                           @RequestParam("status") StatusNotificacaoEnum statusNotificacaoEnum,
                                                           @RequestHeader(value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefasService.alteraStatus(id, statusNotificacaoEnum, token));
    }


}
