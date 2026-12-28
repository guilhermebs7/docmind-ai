package br.com.contratos.service;

import br.com.contratos.dto.response.PerfilResponse;
import br.com.contratos.exception.NegocioException;
import br.com.contratos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarios;

    public UsuarioService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @Transactional
    public PerfilResponse perfil(Long usuarioId){
        var u = usuarios.findComOrganizacaoById(usuarioId)
                .orElseThrow(() -> new NegocioException(HttpStatus.UNAUTHORIZED, "Sessão inválida"));
        return new PerfilResponse(u.getNome(), u.getEmail(), u.getOrganizacao().getNome());
    }

}
