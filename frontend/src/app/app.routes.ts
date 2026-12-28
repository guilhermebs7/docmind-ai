//Ess arquivo será responsável por definir os caminhos de navegação do sistema
import { Routes } from '@angular/router';
import { authGuard, visitanteGuard } from './core/guards/auth.guard';
import { AcessoComponent } from './features/auth/acesso.component';
import { InicioComponent } from './features/inicio/inicio.component';

export const routes: Routes = [
  { path: 'login', component: AcessoComponent, canActivate: [visitanteGuard] },
  { path: 'registrar', component: AcessoComponent, canActivate: [visitanteGuard], data: { cadastro: true } },
  { path: '', component: InicioComponent, canActivate: [authGuard] },
  { path: '**', redirectTo: '' },
];
