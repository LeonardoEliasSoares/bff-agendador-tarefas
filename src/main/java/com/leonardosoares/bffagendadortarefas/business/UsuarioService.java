package com.leonardosoares.bffagendadortarefas.business;

import com.leonardosoares.bffagendadortarefas.business.dto.EnderecoDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.TelefoneDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.UsuarioDTO;
import com.leonardosoares.bffagendadortarefas.infrastructure.client.UsuarioClient;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDTO salvaUsuario(UsuarioDTO usuarioDTO) {
        return usuarioClient.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(UsuarioDTO usuarioDTO) {
        return usuarioClient.login(usuarioDTO);
    }

    public UsuarioDTO buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {
        usuarioClient.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTO atualizarDadosUsuario(UsuarioDTO usuarioDTO, String token) {
        return usuarioClient.atualizarDadosUsuario(usuarioDTO, token);
    }

    public EnderecoDTO atualizaDadosEndereco( Long idEndereco, EnderecoDTO enderecoDTO, String token) {
        return usuarioClient.atualizarDadosEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTO atualizaDadosTelefone(Long idTelefone, TelefoneDTO telefoneDTO, String token) {
        return usuarioClient.atualizarDadosTelefone(telefoneDTO, idTelefone, token);
    }

    public EnderecoDTO adicionaEndereco(String token, EnderecoDTO enderecoDTO) {
        return usuarioClient.adicionarEndereco(enderecoDTO, token);
    }

    public TelefoneDTO adicionaTelefone(String token, TelefoneDTO telefoneDTO) {
        return usuarioClient.adicionarTelefone(telefoneDTO, token);
    }


}
