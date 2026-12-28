import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Router } from '@angular/router';
import { tap } from 'rxjs';
import { LoginRequest, Perfil, RegistroRequest, TokenResponse } from '../models/auth.models';

const CHAVE = 'token';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);

  token() {
    return sessionStorage.getItem(CHAVE);
  }

  login(dados: LoginRequest) {
    return this.autenticar('login', dados);
  }

  registrar(dados: RegistroRequest) {
    return this.autenticar('registrar', dados);
  }

  perfil() {
    return this.http.get<Perfil>('/api/me');
  }

  sair() {
    sessionStorage.removeItem(CHAVE);
    this.router.navigateByUrl('/login');
  }

  private autenticar(rota: string, dados: LoginRequest) {
    return this.http
      .post<TokenResponse>(`/api/auth/${rota}`, dados)
      .pipe(tap((r) => sessionStorage.setItem(CHAVE, r.token)));
  }
}
