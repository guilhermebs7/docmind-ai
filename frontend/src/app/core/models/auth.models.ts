export interface LoginRequest {
     email: string; senha: string; }
     
export interface RegistroRequest extends LoginRequest {
     organizacao: string; nome: string; }

export interface TokenResponse { token: string; }

export interface Perfil { nome: string; 
    email: string; organizacao: string; }
