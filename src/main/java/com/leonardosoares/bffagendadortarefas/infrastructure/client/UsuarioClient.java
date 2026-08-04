package com.leonardosoares.bffagendadortarefas.infrastructure.client;


import com.leonardosoares.bffagendadortarefas.business.dto.EnderecoDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.TelefoneDTO;
import com.leonardosoares.bffagendadortarefas.business.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name="usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping
    UsuarioDTO salvaUsuario(@RequestBody UsuarioDTO usuarioDTO);

    @PostMapping("/login")
    public String login(@RequestBody UsuarioDTO usuarioDTO);

    @GetMapping
    UsuarioDTO buscaUsuarioPorEmail(@RequestParam("email") String email,
                                    @RequestHeader("Authorization") String token);

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTO atualizarDadosUsuario(@RequestBody UsuarioDTO usuarioDTO,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("endereco")
    EnderecoDTO atualizarDadosEndereco(@RequestBody EnderecoDTO enderecoDTO,
                                       @RequestParam("id") Long idEndereco,
                                       @RequestHeader("Authorization") String token);

    @PutMapping("telefone")
    TelefoneDTO atualizarDadosTelefone(@RequestBody TelefoneDTO telefoneDTO,
                                       @RequestParam("id") Long idTelefone,
                                       @RequestHeader("Authorization") String token);

    @PostMapping("endereco")
    EnderecoDTO adicionarEndereco(@RequestBody EnderecoDTO enderecoDTO,
                                  @RequestHeader("Authorization") String token);

    @PostMapping("telefone")
    TelefoneDTO adicionarTelefone(@RequestBody TelefoneDTO telefoneDTO,
                                  @RequestHeader("Authorization") String token);

}
