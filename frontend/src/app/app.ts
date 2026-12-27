//Esse arquivo representa o componente principal da Aplicação Angular
import { HttpClient } from '@angular/common/http';    //importação que realiza requisições HTTP para o backend
import { Component, inject, signal } from '@angular/core';  //Component - Permite criar um componente Angular.    Inject- Permite acessar dependências disponiblizadas pelo Angular.   Signal - Cria um estado reativo que pode atualizar a interface.
import { RouterOutlet } from '@angular/router';      // Permite exibir componentes conforme a rota acessada

@Component({           //@Component informa ao Angular como esse componente deve funcionar
  imports: [RouterOutlet],     //informa quais outros recursos Angular esse componente utiliza
  selector: 'app-root',        // Identifica o componente no HTML , Nesse caso, ele será chamado de app-root
  styleUrl: './app.scss',      // Indica o arquivo de estilos CSS/SCSS
  templateUrl: './app.html',   // Indica o arquivo HTML responsável pela interface
})   
export class App {
  protected readonly api = signal('Verificando a API…');  // o diferencial do signal é que, quando seu valor muda, o Angular atualiza automaticamente os locais da interface que dependem dele


  //Conexão com o backend, Quando o componente é inicializado, ele realiza uma requisição GET para: ap/status , O HttpClient faz a comunicação HTTP, enquando o subcribe() permite tratar o resultado dessa requisição
  constructor() {
    inject(HttpClient).get<{ status: string }>('/api/status').subscribe({  
      next: () => this.api.set('API conectada'),   //cenário quando a requisição funciona 
      error: () => this.api.set('API indisponível. Inicie o backend e recarregue a página.'),
    });
  }
}
