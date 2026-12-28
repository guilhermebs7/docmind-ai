import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { AuthService } from '../../core/services/auth.service';


@Component({
  imports: [ReactiveFormsModule, RouterLink, MatButtonModule, MatInputModule ],
  templateUrl: './acesso.component.html',
  styleUrl: './acesso.component.scss',
})
export class AcessoComponent {
  private auth = inject(AuthService);
  private router = inject(Router);
  protected cadastro = inject(ActivatedRoute).snapshot.data['cadastro'] === true;
  protected erro = signal('');
  protected enviando = signal(false);
  protected form = inject(FormBuilder).nonNullable.group({
    organizacao: ['', this.cadastro ? Validators.required : []],
    nome: ['', this.cadastro ? Validators.required : []],
    email: ['', [Validators.required, Validators.email]],
    senha: ['', this.cadastro ? [Validators.required, Validators.minLength(8), Validators.maxLength(72)] : Validators.required],
  });

  enviar() {
    this.enviando.set(true);
    this.erro.set('');
    const dados = this.form.getRawValue();
    const chamada = this.cadastro ? this.auth.registrar(dados) : this.auth.login(dados);
    chamada.subscribe({
      next: () => this.router.navigateByUrl('/'),
      error: (e) => {
        this.erro.set(e.error?.detail ?? 'Não foi possível conectar. Tente novamente.');
        this.enviando.set(false);
      },
    });
  }
}
