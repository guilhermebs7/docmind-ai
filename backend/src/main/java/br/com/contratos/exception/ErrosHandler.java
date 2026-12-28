package br.com.contratos.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/** Devolve erros no formato ProblemDetail, com mensagens em português. */
@RestControllerAdvice //centraliza o tratamento de erros em um único lugar
public class ErrosHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NegocioException.class) //Define que, sempre que você der um throw new NegocioException(...) no seu código, este método será executado.
    public ProblemDetail negocio(NegocioException e) {
        return ProblemDetail.forStatusAndDetail(e.getStatus(), e.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)    //Captura erros lançados pelo banco de dados quando uma regra de integridade é violada (por exemplo: tentar cadastrar um e-mail ou CPF que já existe em uma coluna UNIQUE, ou tentar deletar um registro que tem filhos vinculados).
    public ProblemDetail conflito(DataIntegrityViolationException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Registro em conflito com um já existente");
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e, // É o erro disparado quando o front-end envia um JSON que falha nas validações @Valid do seu DTO.
                                                                  HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var problema = ProblemDetail.forStatusAndDetail(status, "Confira os campos informados");
        return handleExceptionInternal(e, problema, headers, status, request);
    }
}
