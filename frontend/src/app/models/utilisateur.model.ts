export interface Utilisateur {
  id?: number;
  nom: string;
  prenom: string;
  sexe: string;
  matricule: string;
  email: string;
  motDePasse?: string;
  telephone: string;
  role: string;
  directionId?: number;
  serviceId?: number;
  actif?: boolean;
  directionNom?: string;
  serviceNom?: string;
}

export interface LoginRequest {
  email: string;
  motDePasse: string;
}

export interface LoginResponse {
  token: string;
  type: string;
  id: number;
  email: string;
  role: string;
  nom: string;
  prenom: string;
}

export interface PasswordDTO {
  ancienMotDePasse: string;
  nouveauMotDePasse: string;
}
