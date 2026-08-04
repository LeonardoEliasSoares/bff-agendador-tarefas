package com.leonardosoares.bffagendadortarefas.infrastructure.controller;

import com.leonardosoares.bffagendadortarefas.business.TarefasService;
import com.leonardosoares.bffagendadortarefas.business.dto.TarefasDTO;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "Salvar Tarefas de Usuários", description = "Cria uma nova tarefa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTO> gravarTarefas(@RequestBody TarefasDTO dto,
                                                    @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Busca lista de tarefas por email de usuário", description = "Busca tarefas cadastradas por periodo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<List<TarefasDTO>> buscarTarefasPorEmail(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasPorEmail(token));
    }

    @GetMapping
    @Operation(summary = "Busca tarefas por Periodo", description = "Busca tarefas cadastradas por periodo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<List<TarefasDTO>> buscarTarefasPorPeriodo(
                                                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim,
                                                                    @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasService.buscarTarefasPorPeriodo(dataInicio, dataFim, token));
    }

    @PutMapping
    @Operation(summary = "Altera dados de tarefas", description = "Altera dados de tarefas cadastradas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas alteradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTO> updateTarefa(@RequestParam("id") String id,
                                                   @RequestBody TarefasDTO dto,
                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasService.updateTarefa(id, dto, token));
    }

    @DeleteMapping
    @Operation(summary = "Deleta tarefas por Id", description = "Deleta tarefas cadastadas por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefas deletadas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<Void> deletarTarefa(@RequestParam("id") String id,
                                              @RequestHeader("Authorization") String token) {

        tarefasService.deletarTarefa(id, token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status de tarefas", description = "Altera status das tarefas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status da tarefa alterado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TarefasDTO> alteraStatus(@RequestParam("id") String id,
                                                   @RequestParam("status") StatusNotificacaoEnum statusNotificacaoEnum,
                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasService.alteraStatus(id, statusNotificacaoEnum, token));
    }


}
