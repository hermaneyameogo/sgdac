import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { AuthService } from '../../services/auth.service';
import { Demande } from '../../models/demande.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-demandes-recues',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './demandes-recues.component.html',
  styleUrls: ['./demandes-recues.component.scss']
})
export class DemandesRecuesComponent implements OnInit {
  demandesRecues: Demande[] = [];
  demandesEnAttente: Demande[] = [];
  filteredDemandes: Demande[] = [];
  loading = true;
  activeTab = 'en-attente';
  filterType = '';
  filterStatut = '';

  constructor(private apiService: ApiService, public authService: AuthService) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.loading = true;
    this.apiService.getDemandesEnAttente().subscribe({
      next: (demandes) => {
        this.demandesEnAttente = demandes;
        this.loading = false;
        this.applyFilters();
      },
      error: () => { this.loading = false; }
    });
    this.apiService.getDemandesRecues().subscribe({
      next: (demandes) => {
        this.demandesRecues = demandes;
        this.applyFilters();
      }
    });
  }

  get displayedDemandes(): Demande[] {
    const list = this.activeTab === 'en-attente' ? this.demandesEnAttente : this.demandesRecues;
    return list.filter(d => {
      const matchType = !this.filterType || d.typeDemande === this.filterType;
      const matchStatut = !this.filterStatut || d.statutDemandeur === this.filterStatut;
      return matchType && matchStatut;
    });
  }

  switchTab(tab: string): void {
    this.activeTab = tab;
    this.filterStatut = '';
    this.applyFilters();
  }

  applyFilters(): void {
    // Triggered by ngModelChange — computed property handles it
  }

  valider(id: number, action: string, identifiant: string): void {
    const title = action === 'ACCEPTER' ? `Accepter la demande ${identifiant} ?` : `Rejeter la demande ${identifiant} ?`;
    Swal.fire({
      title,
      input: 'text',
      inputPlaceholder: 'Commentaire (obligatoire)',
      inputValidator: (value) => {
        if (!value) return 'Le commentaire est obligatoire';
        return null;
      },
      showCancelButton: true,
      confirmButtonColor: action === 'ACCEPTER' ? '#28a745' : '#dc3545',
      cancelButtonColor: '#6c757d',
      confirmButtonText: action === 'ACCEPTER' ? 'Accepter' : 'Rejeter',
      cancelButtonText: 'Annuler'
    }).then((result) => {
      if (result.isConfirmed) {
        this.apiService.validerDemande(id, { action, commentaire: result.value }).subscribe({
          next: () => {
            Swal.fire('Succès', `Demande ${action === 'ACCEPTER' ? 'acceptée' : 'rejetée'}`, 'success');
            this.loadData();
          },
          error: (err) => {
            Swal.fire('Erreur', err.error?.message || 'Erreur lors de la validation', 'error');
          }
        });
      }
    });
  }

  isPending(d: Demande): boolean {
    return d.statutDemandeur === 'SOUMISE' || d.statutDemandeur === 'EN_COURS';
  }

  getStatutClass(statut: string): string {
    switch (statut) {
      case 'SOUMISE': return 'statut-soumise';
      case 'EN_COURS': return 'statut-en-cours';
      case 'ACCEPTEE': return 'statut-acceptee';
      case 'REJETEE': return 'statut-rejetee';
      default: return 'bg-secondary';
    }
  }

  getStatutLabel(statut: string): string {
    switch (statut) {
      case 'SOUMISE': return 'Soumise';
      case 'EN_COURS': return 'En cours';
      case 'ACCEPTEE': return 'Acceptée';
      case 'REJETEE': return 'Rejetée';
      default: return statut;
    }
  }
}
