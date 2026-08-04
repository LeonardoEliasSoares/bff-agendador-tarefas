package com.leonardosoares.bffagendadortarefas.infrastructure.client;


import com.leonardosoares.bffagendadortarefas.business.dto.TarefasDTO;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefasClient {

    @PostMapping
    TarefasDTO gravarTarefas(@RequestBody TarefasDTO dto,
                             @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefasDTO> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefasDTO> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim,
            @RequestHeader("Authorization") String token);

    @PutMapping
    TarefasDTO updateTarefa(@RequestParam("id") String id,
                            @RequestBody TarefasDTO dto,
                            @RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletarTarefa(@RequestParam("id") String id,
                       @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefasDTO alteraStatus(@RequestParam("id") String id,
                            @RequestParam("status") StatusNotificacaoEnum statusNotificacaoEnum,
                            @RequestHeader("Authorization") String token);


}
