package com.leonardosoares.bffagendadortarefas.business;

import com.leonardosoares.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.leonardosoares.bffagendadortarefas.infrastructure.client.TarefasClient;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasClient tarefasClient;

    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto) {
        return tarefasClient.gravarTarefas(dto, token);
    }

    public List<TarefasDTOResponse> buscarTarefasPorEmail(String token) {
        return tarefasClient.buscarTarefasPorEmail(token);
    }

    public List<TarefasDTOResponse> buscarTarefasPorPeriodo(LocalDateTime dataInicio,
                                                            LocalDateTime dataFim,
                                                            String token) {
        return tarefasClient.buscarTarefasPorPeriodo(dataInicio, dataFim, token);
    }

    public TarefasDTOResponse updateTarefa(String id, TarefasDTORequest dto, String token) {
        return tarefasClient.updateTarefa(id, dto, token);
    }

    public void deletarTarefa(String id, String token) {
        tarefasClient.deletarTarefa(id,token);
    }

    public TarefasDTOResponse alteraStatus(String id, StatusNotificacaoEnum statusNotificacaoEnum, String token) {
       return tarefasClient.alteraStatus(id, statusNotificacaoEnum, token);
    }

}
