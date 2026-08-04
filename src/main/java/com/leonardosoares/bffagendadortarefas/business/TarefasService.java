package com.leonardosoares.bffagendadortarefas.business;

import com.leonardosoares.bffagendadortarefas.business.dto.TarefasDTO;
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

    public TarefasDTO gravarTarefa(String token, TarefasDTO dto) {
        return tarefasClient.gravarTarefas(dto, token);
    }

    public List<TarefasDTO> buscarTarefasPorEmail(String token) {
        return tarefasClient.buscarTarefasPorEmail(token);
    }

    public List<TarefasDTO> buscarTarefasPorPeriodo(LocalDateTime dataInicio,
                                                    LocalDateTime dataFim,
                                                    String token) {
        return tarefasClient.buscarTarefasPorPeriodo(dataInicio, dataFim, token);
    }

    public TarefasDTO updateTarefa(String id, TarefasDTO dto, String token) {
        return tarefasClient.updateTarefa(id, dto, token);
    }

    public void deletarTarefa(String id, String token) {
        tarefasClient.deletarTarefa(id,token);
    }

    public TarefasDTO alteraStatus(String id, StatusNotificacaoEnum statusNotificacaoEnum, String token) {
       return tarefasClient.alteraStatus(id, statusNotificacaoEnum, token);
    }

}
