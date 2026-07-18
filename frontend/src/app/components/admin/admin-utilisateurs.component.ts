import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Utilisateur } from '../../models/utilisateur.model';
import { Direction, Service } from '../../models/organigramme.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-admin-utilisateurs',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-utilisateurs.component.html',
  styleUrls: ['./admin-utilisateurs.component.scss']
})
export class AdminUtilisateursComponent implements OnInit {
  utilisateurs: Utilisateur[] = [];
  directions: Direction[] = [];
  services: Service[] = [];
  loading = true;
  showForm = false;
  editingId: number | null = null;
  filterRole = '';

  form: Utilisateur = this.getEmptyForm();

  roles = ['AGENT', 'CHEF_SERVICE', 'DIRECTEUR', 'DIRECTEUR_GENERAL', 'SRH', 'DRH', 'SG', 'MINISTRE', 'ADMIN'];
  rolesNeedingDirection = ['AGENT', 'CHEF_SERVICE', 'DIRECTEUR'];

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.apiService.getUtilisateurs().subscribe({
      next: (users) => { this.utilisateurs = users; this.loading = false; },
      error: () => { this.loading = false; }
    });
    this.apiService.getDirections().subscribe({
      next: (dirs) => { this.directions = dirs; }
    });
    this.apiService.getServices().subscribe({
      next: (svcs) => { this.services = svcs; }
    });
  }

  get filteredUtilisateurs(): Utilisateur[] {
    if (!this.filterRole) return this.utilisateurs;
    return this.utilisateurs.filter(u => u.role === this.filterRole);
  }

  get filteredServices(): Service[] {
    if (!this.form.directionId) return this.services;
    return this.services.filter(s => s.directionId === this.form.directionId);
  }

  get needsDirection(): boolean {
    return this.rolesNeedingDirection.includes(this.form.role);
  }

  get needsService(): boolean {
    return this.form.role === 'AGENT' || this.form.role === 'CHEF_SERVICE';
  }

  openCreate(): void {
    this.form = this.getEmptyForm();
    this.editingId = null;
    this.showForm = true;
  }

  openEdit(user: Utilisateur): void {
    this.form = { ...user };
    this.editingId = user.id!;
    this.showForm = true;
  }

  save(): void {
    if (!this.form.nom || !this.form.prenom || !this.form.email || !this.form.matricule) {
      Swal.fire('Attention', 'Veuillez remplir tous les champs obligatoires', 'warning');
      return;
    }

    const operation = this.editingId
      ? this.apiService.updateUtilisateur(this.editingId, this.form)
      : this.apiService.createUtilisateur(this.form);

    operation.subscribe({
      next: () => {
        this.showForm = false;
        this.loadData();
        Swal.fire('Succès', this.editingId ? 'Utilisateur modifié' : 'Utilisateur créé', 'success');
      },
      error: (err) => {
        Swal.fire('Erreur', err.error?.message || 'Erreur', 'error');
      }
    });
  }

  delete(id: number): void {
    Swal.fire({
      title: 'Désactiver cet utilisateur ?',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#dc3545',
      confirmButtonText: 'Oui, désactiver'
    }).then(result => {
      if (result.isConfirmed) {
        this.apiService.deleteUtilisateur(id).subscribe({
          next: () => { this.loadData(); Swal.fire('Désactivé', '', 'success'); }
        });
      }
    });
  }

  resetPassword(id: number): void {
    this.apiService.reinitialiserMotDePasse(id).subscribe({
      next: () => Swal.fire('Succès', 'Mot de passe réinitialisé à password123', 'success')
    });
  }

  getRoleLabel(role: string): string {
    const labels: Record<string, string> = {
      'AGENT': 'Agent', 'CHEF_SERVICE': 'Chef de service', 'DIRECTEUR': 'Directeur',
      'DIRECTEUR_GENERAL': 'DG', 'SRH': 'SRH', 'DRH': 'DRH', 'SG': 'SG',
      'MINISTRE': 'Ministre', 'ADMIN': 'Admin'
    };
    return labels[role] || role;
  }

  private getEmptyForm(): Utilisateur {
    return {
      nom: '', prenom: '', sexe: 'M', matricule: '', email: '',
      telephone: '', role: 'AGENT', actif: true
    };
  }
}
