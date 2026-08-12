package com.leonardosoares.bffagendadortarefas.business;

import com.leonardosoares.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.leonardosoares.bffagendadortarefas.infrastructure.client.EmailClient;
import com.leonardosoares.bffagendadortarefas.infrastructure.client.TarefasClient;
import com.leonardosoares.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {
        emailClient.enviaEmail(dto);
    }
}
