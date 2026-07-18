import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { AuthService } from '../../services/auth.service';
import { Demande, HistoriqueValidation } from '../../models/demande.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-demande-detail',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './demande-detail.component.html',
  styleUrls: ['./demande-detail.component.scss']
})
export class DemandeDetailComponent implements OnInit {
  demande: Demande | null = null;
  historique: HistoriqueValidation[] = [];
  loading = true;
  actionComment = '';

  constructor(
    private route: ActivatedRoute,
    public router: Router,
    private apiService: ApiService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.loadDemande(id);
    }
  }

  loadDemande(id: number): void {
    this.apiService.getDemandeById(id).subscribe({
      next: (demande) => {
        this.demande = demande;
        this.loading = false;
        this.loadHistorique(id);
      },
      error: () => {
        this.loading = false;
        Swal.fire('Erreur', 'Demande non trouvée', 'error');
        this.router.navigate(['/dashboard']);
      }
    });
  }

  loadHistorique(id: number): void {
    this.apiService.getHistorique(id).subscribe({
      next: (historique) => { this.historique = historique; }
    });
  }

  valider(action: string): void {
    const title = action === 'ACCEPTER' ? 'Accepter cette demande ?' : 'Rejeter cette demande ?';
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
      if (result.isConfirmed && this.demande?.id) {
        this.apiService.validerDemande(this.demande.id, {
          action,
          commentaire: result.value
        }).subscribe({
          next: (updated) => {
            this.demande = updated;
            this.loadHistorique(this.demande.id!);
            Swal.fire('Succès', `Demande ${action === 'ACCEPTER' ? 'acceptée' : 'rejetée'}`, 'success');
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

  getRoleLabel(role: string): string {
    const labels: Record<string, string> = {
      'AGENT': 'Agent',
      'CHEF_SERVICE': 'Chef de service',
      'DIRECTEUR': 'Directeur',
      'DIRECTEUR_GENERAL': 'Directeur Général',
      'SRH': 'SRH',
      'DRH': 'DRH',
      'SG': 'Secrétaire Général',
      'MINISTRE': 'Ministre',
      'ADMIN': 'Administrateur'
    };
    return labels[role] || role;
  }

  canValidate(): boolean {
    if (!this.demande) return false;
    if (this.demande.statutDemandeur === 'ACCEPTEE' || this.demande.statutDemandeur === 'REJETEE') return false;
    if (!this.authService.isValidateur() && !this.authService.hasRole('ADMIN')) return false;
    return true;
  }
}
