import { Component, inject, signal } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { Perfil } from '../../core/models/auth.models';
import { AuthService } from '../../core/services/auth.service';

@Component({
  imports: [MatButtonModule],
  templateUrl: './inicio.component.html',
})
export class InicioComponent {
  protected auth = inject(AuthService);
  protected perfil = signal<Perfil | null>(null);
  protected mensagem = signal('Carregando…');

  constructor() {
    this.auth.perfil().subscribe({
      next: (p) => this.perfil.set(p),
      error: () => this.mensagem.set('Não foi possível carregar seu perfil. Recarregue a página.'),
    });
  }
}
