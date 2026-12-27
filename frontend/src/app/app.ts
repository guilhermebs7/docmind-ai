import { HttpClient } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App {
  protected readonly api = signal('Verificando a API…');

  constructor() {
    inject(HttpClient).get<{ status: string }>('/api/status').subscribe({
      next: () => this.api.set('API conectada'),
      error: () => this.api.set('API indisponível. Inicie o backend e recarregue a página.'),
    });
  }
}
