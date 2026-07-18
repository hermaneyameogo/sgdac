import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { Demande } from '../../models/demande.model';

@Component({
  selector: 'app-mes-demandes',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './mes-demandes.component.html',
  styleUrls: ['./mes-demandes.component.scss']
})
export class MesDemandesComponent implements OnInit {
  demandes: Demande[] = [];
  filteredDemandes: Demande[] = [];
  loading = true;
  filterStatut = '';
  filterType = '';

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.loadDemandes();
  }

  loadDemandes(): void {
    this.apiService.getMesDemandes().subscribe({
      next: (demandes) => {
        this.demandes = demandes;
        this.applyFilters();
        this.loading = false;
      },
      error: () => { this.loading = false; }
    });
  }

  applyFilters(): void {
    this.filteredDemandes = this.demandes.filter(d => {
      const matchStatut = !this.filterStatut || d.statutDemandeur === this.filterStatut;
      const matchType = !this.filterType || d.typeDemande === this.filterType;
      return matchStatut && matchType;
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
