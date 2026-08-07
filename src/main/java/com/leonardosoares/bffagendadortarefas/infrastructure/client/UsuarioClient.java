package com.leonardosoares.bffagendadortarefas.infrastructure.client;


import com.leonardosoares.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name="usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping
    UsuarioDTOResponse salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO);

    @PostMapping("/login")
    public String login(@RequestBody LoginDTORequest usuarioDTO);

    @GetMapping
    UsuarioDTOResponse buscaUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTOResponse atualizarDadosUsuario(@RequestBody UsuarioDTORequest usuarioDTO,
                                             @RequestHeader("Authorization") String token);

    @PutMapping("endereco")
    EnderecoDTOResponse atualizarDadosEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                               @RequestParam("id") Long idEndereco,
                                               @RequestHeader("Authorization") String token);

    @PutMapping("telefone")
    TelefoneDTOResponse atualizarDadosTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                               @RequestParam("id") Long idTelefone,
                                               @RequestHeader("Authorization") String token);

    @PostMapping("endereco")
    EnderecoDTOResponse adicionarEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                          @RequestHeader("Authorization") String token);

    @PostMapping("telefone")
    TelefoneDTOResponse adicionarTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                          @RequestHeader("Authorization") String token);

}
