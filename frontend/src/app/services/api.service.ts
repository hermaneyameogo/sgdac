import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Demande, ValidationDTO, HistoriqueValidation, DashboardStats } from '../models/demande.model';
import { Utilisateur } from '../models/utilisateur.model';
import { Direction, Service } from '../models/organigramme.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  // Organigramme
  getDirections(): Observable<Direction[]> {
    return this.http.get<Direction[]>(`${this.apiUrl}/organigramme/directions`);
  }

  getServices(): Observable<Service[]> {
    return this.http.get<Service[]>(`${this.apiUrl}/organigramme/services`);
  }

  getServicesByDirection(directionId: number): Observable<Service[]> {
    return this.http.get<Service[]>(`${this.apiUrl}/organigramme/directions/${directionId}/services`);
  }

  createDirection(dto: Direction): Observable<Direction> {
    return this.http.post<Direction>(`${this.apiUrl}/organigramme/directions`, dto);
  }

  updateDirection(id: number, dto: Direction): Observable<Direction> {
    return this.http.put<Direction>(`${this.apiUrl}/organigramme/directions/${id}`, dto);
  }

  deleteDirection(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/organigramme/directions/${id}`);
  }

  createService(dto: Service): Observable<Service> {
    return this.http.post<Service>(`${this.apiUrl}/organigramme/services`, dto);
  }

  updateService(id: number, dto: Service): Observable<Service> {
    return this.http.put<Service>(`${this.apiUrl}/organigramme/services/${id}`, dto);
  }

  deleteService(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/organigramme/services/${id}`);
  }

  // Utilisateurs
  getUtilisateurs(): Observable<Utilisateur[]> {
    return this.http.get<Utilisateur[]>(`${this.apiUrl}/utilisateurs`);
  }

  getUtilisateur(id: number): Observable<Utilisateur> {
    return this.http.get<Utilisateur>(`${this.apiUrl}/utilisateurs/${id}`);
  }

  createUtilisateur(dto: Utilisateur): Observable<Utilisateur> {
    return this.http.post<Utilisateur>(`${this.apiUrl}/utilisateurs`, dto);
  }

  updateUtilisateur(id: number, dto: Utilisateur): Observable<Utilisateur> {
    return this.http.put<Utilisateur>(`${this.apiUrl}/utilisateurs/${id}`, dto);
  }

  deleteUtilisateur(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/utilisateurs/${id}`);
  }

  reinitialiserMotDePasse(id: number): Observable<any> {
    return this.http.post(`${this.apiUrl}/utilisateurs/${id}/reinitialiser-mot-de-passe`, {});
  }

  // Demandes
  creerDemande(dto: Demande): Observable<Demande> {
    return this.http.post<Demande>(`${this.apiUrl}/demandes`, dto);
  }

  getMesDemandes(): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/mes-demandes`);
  }

  getMesDemandesParType(type: string): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/mes-demandes/type/${type}`);
  }

  getMesDemandesParStatut(statut: string): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/mes-demandes/statut/${statut}`);
  }

  getDemandeById(id: number): Observable<Demande> {
    return this.http.get<Demande>(`${this.apiUrl}/demandes/${id}`);
  }

  getHistorique(id: number): Observable<HistoriqueValidation[]> {
    return this.http.get<HistoriqueValidation[]>(`${this.apiUrl}/demandes/${id}/historique`);
  }

  getDemandesEnAttente(): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/en-attente`);
  }

  getDemandesRecues(): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/recues`);
  }

  validerDemande(id: number, dto: ValidationDTO): Observable<Demande> {
    return this.http.post<Demande>(`${this.apiUrl}/demandes/${id}/valider`, dto);
  }

  getDashboard(): Observable<DashboardStats> {
    return this.http.get<DashboardStats>(`${this.apiUrl}/demandes/dashboard`);
  }

  getToutesLesDemandes(): Observable<Demande[]> {
    return this.http.get<Demande[]>(`${this.apiUrl}/demandes/toutes`);
  }
}
