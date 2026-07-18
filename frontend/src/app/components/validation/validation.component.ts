import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { AuthService } from '../../services/auth.service';
import { Demande } from '../../models/demande.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-validation',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './validation.component.html',
  styleUrls: ['./validation.component.scss']
})
export class ValidationComponent implements OnInit {
  demandesEnAttente: Demande[] = [];
  toutesLesDemandes: Demande[] = [];
  loading = true;
  filterType = '';
  activeTab = 'en-attente';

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
      },
      error: () => { this.loading = false; }
    });

    if (this.authService.hasRole('ADMIN')) {
      this.apiService.getToutesLesDemandes().subscribe({
        next: (demandes) => { this.toutesLesDemandes = demandes; }
      });
    }
  }

  get displayedDemandes(): Demande[] {
    const list = this.activeTab === 'en-attente' ? this.demandesEnAttente : this.toutesLesDemandes;
    if (!this.filterType) return list;
    return list.filter(d => d.typeDemande === this.filterType);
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
      case 'ACCEPTEE': return 'Acceptee';
      case 'REJETEE': return 'Rejetee';
      default: return statut;
    }
  }
}
