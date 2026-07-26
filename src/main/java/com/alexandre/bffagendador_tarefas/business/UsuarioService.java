package com.alexandre.bffagendador_tarefas.business;

import com.alexandre.bffagendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.alexandre.bffagendador_tarefas.business.dto.in.LoginRequestDTO;
import com.alexandre.bffagendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.alexandre.bffagendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.alexandre.bffagendador_tarefas.business.dto.out.EnderecoDTOResponse;
import com.alexandre.bffagendador_tarefas.business.dto.out.TelefoneDTOResponse;
import com.alexandre.bffagendador_tarefas.business.dto.out.UsuarioDTOResponse;
import com.alexandre.bffagendador_tarefas.business.dto.out.ViaCepDTOResponse;
import com.alexandre.bffagendador_tarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioDTOResponse salvaUsuarioDTO(UsuarioDTORequest usuarioDTO){

       return client.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginRequestDTO usuarioDTO){
        return client.login(usuarioDTO);
    }


    public UsuarioDTOResponse buscaUsuarioPorEmail(String email, String token) {

        return client.getUsuarioPorEmail(email, token);
    }

    /**
     * @param email
     */
    public void deleteByEmail(String email, String token) {

        client.deleteusuarioPorEmail(email,token);
    }

    //Atualizacao dos dados da tabela usuario
    // A orientação é buscar o usuario via token
    public UsuarioDTOResponse atualizaDadosUsuario(UsuarioDTORequest usuarioDTO, String token){

        return client.atualizaDadosUsuario(usuarioDTO,token);
    }

    public List<UsuarioDTOResponse> findAllUsuarios(String token){

        return client.findAllUsuario(token);

    }

    public EnderecoDTOResponse atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token){

       return client.atualizaEndereco(enderecoDTO,idEndereco,token);


    }

    public TelefoneDTOResponse atualizaTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token){

        return client.atualizaTelefone(telefoneDTO,idTelefone,token);
    }

    public EnderecoDTOResponse cadastroDeEndereco(EnderecoDTORequest dto, String token){

        return client.cadastraEndereco(dto,token);

    }

    public TelefoneDTOResponse cadastroDeTelefone(String token, TelefoneDTORequest dto){

       return client.cadastraTelefone(dto,token);
    }

    public void deleteByEndereco(Long enderecoId,String token) {

        client.exclusaoDeEndereco(enderecoId,token);

    }

    public void deleteByTelefone(Long telefoneId,String token) {

       client.exclusaoDeTelefone(telefoneId,token);
    }

    public UsuarioDTOResponse validaOuCriaUsuario(String email, String senha) {
        try {
            // Tenta fazer login para verificar se o usuário existe
            LoginRequestDTO loginDTO = LoginRequestDTO.builder()
                    .email(email)
                    .senha(senha)
                    .build();

            String token = client.login(loginDTO);

            // Se chegou aqui, o usuário existe e as credenciais estão corretas
            log.info("Usuário {} já existe e foi autenticado com sucesso", email);
            return client.getUsuarioPorEmail(email, token);

        } catch (Exception e) {
            // Se deu erro (401 - Unauthorized), o usuário não existe ou a senha está incorreta
            log.warn("Usuário {} não encontrado ou senha incorreta. Criando novo usuário...", email);

            // Cria o novo usuário
            UsuarioDTORequest novoUsuario = UsuarioDTORequest.builder()
                    .nome("Administrador do Sistema")
                    .email(email)
                    .senha(senha)
                    .build();

            UsuarioDTOResponse usuarioCriado = client.salvaUsuario(novoUsuario);
            log.info("Usuário {} criado com sucesso", email);

            return usuarioCriado;
        }
    }

    public ViaCepDTOResponse buscarEnderecoPorCEP(String cep){

        return client.buscarDadosCEP(cep);
    }
}
