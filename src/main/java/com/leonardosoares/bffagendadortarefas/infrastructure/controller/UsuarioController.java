package com.leonardosoares.bffagendadortarefas.infrastructure.controller;


import com.leonardosoares.bffagendadortarefas.business.UsuarioService;
import com.leonardosoares.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.leonardosoares.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.leonardosoares.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuário", description = "Cadastro e login de usuário")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Salvar Usuário", description = "Cria um novo usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso"),
            @ApiResponse(responseCode = "400", description = "Usuário já cadastrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<UsuarioDTOResponse> salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO) {
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));
    }

    @PostMapping("/login")
    @Operation(summary = "Login Usuário", description = "Login do usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário logado"),
            @ApiResponse(responseCode = "401", description = "Credenciais inválidas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public String login(@RequestBody LoginDTORequest usuarioDTO) {
        return usuarioService.loginUsuario(usuarioDTO);
    }

    @GetMapping
    @Operation(summary = "Buscar dados de Usuários por email", description = "Buscar dados do usua´rio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<UsuarioDTOResponse> buscaUsuarioPorEmail(@RequestParam("email") String email,
                                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deletar Usuários por id", description = "Deletar usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<Void> deletaUsuarioPorEmail(@PathVariable String email,
                                                      @RequestHeader("Authorization") String token) {

        usuarioService.deletaUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "Atualizar dados do Usuários", description = "Atualizar dados de usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<UsuarioDTOResponse> atualizarDadosUsuario(@RequestBody UsuarioDTORequest usuarioDTO,
                                                                    @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosUsuario(usuarioDTO, token));
    }

    @PutMapping("endereco")
    @Operation(summary = "Atualiza endereço de Usuário", description = "Atualiza endereço de usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Endereço não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<EnderecoDTOResponse> atualizarDadosEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                                                      @RequestParam("id") Long idEndereco,
                                                                      @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizaDadosEndereco(idEndereco, enderecoDTO, token));
    }

    @PutMapping("telefone")
    @Operation(summary = "Atualiza telefone de Usuário", description = "Atualiza telefone de usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Telefone não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TelefoneDTOResponse> atualizarDadosTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                                                      @RequestParam("id") Long idTelefone,
                                                                      @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizaDadosTelefone(idTelefone, telefoneDTO, token));
    }

    @PostMapping("endereco")
    @Operation(summary = "Salva endereço de Usuário", description = "Salva endereço de usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<EnderecoDTOResponse> adicionarEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                                                 @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.adicionaEndereco(token, enderecoDTO));
    }

    @PostMapping("telefone")
    @Operation(summary = "Salva telefone de Usuário", description = "Salva telefone de usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "telefone salvo com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    public ResponseEntity<TelefoneDTOResponse> adicionarTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                                                 @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.adicionaTelefone(token, telefoneDTO));
    }


}
