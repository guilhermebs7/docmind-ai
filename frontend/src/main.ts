//Esse é o arquivo que inicia a aplicação Angular
import { bootstrapApplication } from '@angular/platform-browser';  
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig)    // define qual será o componente principal : App, e quais configurações serão utilizadas : appConfig
  .catch((err) => console.error(err));
