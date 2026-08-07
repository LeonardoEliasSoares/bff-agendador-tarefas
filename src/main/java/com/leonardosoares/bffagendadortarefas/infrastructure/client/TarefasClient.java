package com.leonardosoares.bffagendadortarefas.infrastructure.client;


import com.leonardosoares.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefasClient {

    @PostMapping
    TarefasDTOResponse gravarTarefas(@RequestBody TarefasDTORequest dto,
                                     @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefasDTOResponse> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefasDTOResponse> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim,
            @RequestHeader("Authorization") String token);

    @PutMapping
    TarefasDTOResponse updateTarefa(@RequestParam("id") String id,
                                    @RequestBody TarefasDTORequest dto,
                                    @RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletarTarefa(@RequestParam("id") String id,
                       @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefasDTOResponse alteraStatus(@RequestParam("id") String id,
                                    @RequestParam("status") StatusNotificacaoEnum statusNotificacaoEnum,
                                    @RequestHeader("Authorization") String token);


}
