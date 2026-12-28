package br.com.contratos.service;

import br.com.contratos.dto.request.LoginRequest;
import br.com.contratos.dto.request.RegistroRequest;
import br.com.contratos.dto.response.TokenResponse;
import br.com.contratos.entity.Organizacao;
import br.com.contratos.entity.Usuario;
import br.com.contratos.exception.NegocioException;
import br.com.contratos.repository.OrganizacaoRepository;
import br.com.contratos.repository.UsuarioRepository;
import br.com.contratos.security.TokenService;
import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final OrganizacaoRepository organizacoes;
    private final PasswordEncoder encoder;
    private final TokenService tokens;

    public AuthService(UsuarioRepository usuarios, OrganizacaoRepository organizacoes, PasswordEncoder encoder, TokenService tokens) {
        this.usuarios = usuarios;
        this.organizacoes = organizacoes;
        this.encoder = encoder;
        this.tokens = tokens;
    }

    @Transactional
    public TokenResponse registrar(RegistroRequest dados){
        String email= normalizar(dados.email());
        if(senhaLongaDemais(dados.senha())){
            throw new NegocioException(HttpStatus.BAD_REQUEST, "Senha longa demais");
        }
        if(usuarios.existsByEmail(email)){
            throw new NegocioException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }
        var organizacao = organizacoes.save(new Organizacao(dados.organizacao().trim()));
        var usuario = usuarios.save(new Usuario(organizacao, dados.nome().trim(),email,encoder.encode(dados.senha())));
        return new TokenResponse(tokens.gerar(usuario));
    }
    @Transactional(readOnly = true)
    public TokenResponse login(LoginRequest dados) {
        var usuario = usuarios.findByEmail(normalizar(dados.email()))
                .filter(u -> !senhaLongaDemais(dados.senha())
                        && encoder.matches(dados.senha(), u.getSenhaHash()))
                .orElseThrow(() -> new NegocioException(
                        HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos"));
        return new TokenResponse(tokens.gerar(usuario));
    }

    private static String normalizar(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
    private static boolean senhaLongaDemais(String senha) {
        return senha.getBytes(StandardCharsets.UTF_8).length > 72; // limite do BCrypt(verifica se a senha ultrapassa o limite max de 72 bytes exigido pelo algoritmo BCrypt)
    }

}
