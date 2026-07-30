package com.leonardosoares.bffagendadortarefas.infrastructure.controller;


import com.leonardosoares.bffagendadortarefas.business.UsuarioService;
import com.leonardosoares.bffagendadortarefas.business.dto.EnderecoDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.TelefoneDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.UsuarioDTO;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDTO> salvaUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));
    }

    @PostMapping("/login")
    public String login(@RequestBody UsuarioDTO usuarioDTO) {
        return usuarioService(usuarioDTO);
    }

    @GetMapping
    public ResponseEntity<UsuarioDTO> buscaUsuarioPorEmail(@RequestParam("email") String email,
                                                           @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletaUsuarioPorEmail(@PathVariable String email,
                                                      @RequestHeader("Authorization") String token) {

        usuarioService.deletaUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<UsuarioDTO> atualizarDadosUsuario(@RequestBody UsuarioDTO usuarioDTO,
                                                            @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosUsuario(usuarioDTO, token));

    }

    @PutMapping("endereco")
    public ResponseEntity<EnderecoDTO> atualizarDadosEndereco(@RequestBody EnderecoDTO enderecoDTO,
                                                              @RequestParam("id") Long idEndereco,
                                                              @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizaDadosEndereco(idEndereco, enderecoDTO, token));
    }

    @PutMapping("telefone")
    public ResponseEntity<TelefoneDTO> atualizarDadosTelefone(@RequestBody TelefoneDTO telefoneDTO,
                                                              @RequestParam("id") Long idTelefone,
                                                              @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizaDadosTelefone(idTelefone, telefoneDTO, token));
    }

    @PostMapping("endereco")
    public ResponseEntity<EnderecoDTO> adicionarEndereco(@RequestBody EnderecoDTO enderecoDTO,
                                                         @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.adicionaEndereco(token, enderecoDTO));
    }

    @PostMapping("telefone")
    public ResponseEntity<TelefoneDTO> adicionarTelefone(@RequestBody TelefoneDTO telefoneDTO,
                                                         @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.adicionaTelefone(token, telefoneDTO));
    }


}
