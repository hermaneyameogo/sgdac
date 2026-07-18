import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { AuthService } from '../../services/auth.service';
import { DashboardStats, Demande } from '../../models/demande.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  stats: DashboardStats | null = null;
  mesDemandes: Demande[] = [];
  demandesEnAttente: Demande[] = [];
  loading = true;

  constructor(private apiService: ApiService, public authService: AuthService) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.loading = true;

    try {
      this.apiService.getDashboard().subscribe({
        next: (stats) => { this.stats = stats; },
        error: (err) => { console.error('Dashboard error:', err); }
      });

      this.apiService.getMesDemandes().subscribe({
        next: (demandes) => {
          this.mesDemandes = demandes ? demandes.slice(0, 5) : [];
          this.loading = false;
        },
        error: (err) => {
          console.error('Mes demandes error:', err);
          this.loading = false;
        }
      });

      if (this.authService.isValidateur() || this.authService.hasRole('ADMIN')) {
        this.apiService.getDemandesEnAttente().subscribe({
          next: (demandes) => { this.demandesEnAttente = demandes ? demandes.slice(0, 5) : []; },
          error: (err) => { console.error('En attente error:', err); }
        });
      }
    } catch (e) {
      console.error('LoadData catch:', e);
      this.loading = false;
    }

    setTimeout(() => { this.loading = false; }, 5000);
  }

  getPercent(value: number): number {
    if (!this.stats || this.stats.totalDemandes === 0) return 0;
    return (value / this.stats.totalDemandes) * 100;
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
      confirmButtonColor: action === 'ACCEPTER' ? '#198754' : '#dc3545',
      cancelButtonColor: '#6c757d',
      confirmButtonText: action === 'ACCEPTER' ? 'Accepter' : 'Rejeter',
      cancelButtonText: 'Annuler'
    }).then((result) => {
      if (result.isConfirmed) {
        this.apiService.validerDemande(id, { action, commentaire: result.value }).subscribe({
          next: () => {
            Swal.fire('Succes', `Demande ${action === 'ACCEPTER' ? 'acceptee' : 'rejetee'}`, 'success');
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
