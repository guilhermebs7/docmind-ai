package br.com.contratos.security;

import br.com.contratos.entity.Usuario;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class TokenService {
    private final JwtEncoder encoder;    //responsavel por codificar e assinar o token

    public TokenService(JwtEncoder encoder) { this.encoder = encoder; }


    public String gerar(Usuario usuario){
        var agora= Instant.now();  //captura o momento exato atual(data e hora em UTC) para registrar quando o token foi criado e calcular quando ele vai expirar
        var claims= JwtClaimsSet.builder()   //claims - são pares de chave/valor que carregam informações e metadados sobre um usuário ,o próprio token ou a autenticação.
                .issuer("contratos")          //deffine o emissor do token(identifica que foi o sistema "contratos" que gerou essa credencial).
                .subject(usuario.getId().toString())            //define o dono do token
                .claim("org", usuario.getOrganizacao().getId())    //adiciona uma informação personalizada chamada "org", guardando o ID da organização a qual o usuário pertence
                .issuedAt(agora)
                .expiresAt(agora.plus(Duration.ofHours(1)))
                .build(); //finaliza e constroi
        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        return encoder.encode(JwtEncoderParameters.from(header,claims)).getTokenValue();   //junta o cabeçalho e as informações , usa o encoder para criptografar/assinar tudo usando  a chave secreta
    }
}
