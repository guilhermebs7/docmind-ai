package br.com.contratos.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration   //Indica ao Spring que a classe anotada é uma fonte de definições de beans.
@EnableAsync     //Habilita a capacidade do Spring de executar métodos em segundo plano( em threads separadas) sem travar o fluxo principal da aplicação
public class AsyncConfig {
}
//na prática o objetivo é não deixar o usuário esperando na tela enquanto o sistema faz tarefas demoradas. Ex:Imagine que voc~e tem um método que salva um contrato no bd e depois envia um e-mail de confirmação(que demora 5 ssegundo para enviar). Sem a classe AsyncConfig o usuário clica em "salvar contrato" e a tela fica carregando por 5,1 segundos até o e-mail terminar de ser enviado. Com a sua classe AsyncConfig o sistema salva o contrato e em 0,1 segundo já lobera a tela do usuário imediatamente.