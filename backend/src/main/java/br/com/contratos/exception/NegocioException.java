package br.com.contratos.exception;

import org.springframework.http.HttpStatus;
//é uma classe de exception personalizada criada para representar erros de regras de negocios , permitindo que carregue junto com a mensagem de erro o código de status HTTP exato que deve ser devolvido para o cliente.
public class NegocioException extends RuntimeException{
    private final HttpStatus status;

    public NegocioException(HttpStatus status, String mensagem) {
        super(mensagem);
        this.status = status;
    }

    public HttpStatus getStatus() { return status; }
}
