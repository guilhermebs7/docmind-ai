import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = () =>
  inject(AuthService).token() ? true : inject(Router).parseUrl('/login');

export const visitanteGuard: CanActivateFn = () =>
  inject(AuthService).token() ? inject(Router).parseUrl('/') : true;
