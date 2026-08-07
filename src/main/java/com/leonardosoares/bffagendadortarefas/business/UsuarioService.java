package com.leonardosoares.bffagendadortarefas.business;

import com.leonardosoares.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import com.leonardosoares.bffagendadortarefas.infrastructure.client.UsuarioClient;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDTOResponse salvaUsuario(UsuarioDTORequest usuarioDTO) {
        return usuarioClient.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginDTORequest usuarioDTO) {
        return usuarioClient.login(usuarioDTO);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {
        usuarioClient.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse atualizarDadosUsuario(UsuarioDTORequest usuarioDTO, String token) {
        return usuarioClient.atualizarDadosUsuario(usuarioDTO, token);
    }

    public EnderecoDTOResponse atualizaDadosEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {
        return usuarioClient.atualizarDadosEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTOResponse atualizaDadosTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token) {
        return usuarioClient.atualizarDadosTelefone(telefoneDTO, idTelefone, token);
    }

    public EnderecoDTOResponse adicionaEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return usuarioClient.adicionarEndereco(enderecoDTO, token);
    }

    public TelefoneDTOResponse adicionaTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return usuarioClient.adicionarTelefone(telefoneDTO, token);
    }

}
