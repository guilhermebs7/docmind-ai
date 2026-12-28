//Esse arquivo configura recursos que estarão disponíveis para a aplicação 
import { provideHttpClient, withInterceptors } from '@angular/common/http';    //Disponibiliza o HttpClient para realizar requisições HTTP
import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';  //ProvideBrowser... Disponibiliza mecanismos para tratar erros globais que acontecem no navegador
import { provideRouter } from '@angular/router'; //Disponibiliza o sistema de rotas do Angular
import { routes } from './app.routes';
import { authInterceptor } from './core/interceptors/auth.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [provideBrowserGlobalErrorListeners(), provideRouter(routes), provideHttpClient(withInterceptors([authInterceptor]))],
};
