import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { Demande } from '../../models/demande.model';

@Component({
  selector: 'app-admin-demandes',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './admin-demandes.component.html',
  styleUrls: ['./admin-demandes.component.scss']
})
export class AdminDemandesComponent implements OnInit {
  demandes: Demande[] = [];
  filtered: Demande[] = [];
  loading = true;
  filterStatut = '';
  filterType = '';

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.apiService.getToutesLesDemandes().subscribe({
      next: (d) => { this.demandes = d; this.applyFilters(); this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  applyFilters(): void {
    this.filtered = this.demandes.filter(d => {
      const ms = !this.filterStatut || d.statutDemandeur === this.filterStatut;
      const mt = !this.filterType || d.typeDemande === this.filterType;
      return ms && mt;
    });
  }

  getStatutClass(s: string): string {
    switch (s) {
      case 'SOUMISE': return 'statut-soumise';
      case 'EN_COURS': return 'statut-en-cours';
      case 'ACCEPTEE': return 'statut-acceptee';
      case 'REJETEE': return 'statut-rejetee';
      default: return 'bg-secondary';
    }
  }

  getStatutLabel(s: string): string {
    switch (s) {
      case 'SOUMISE': return 'Soumise';
      case 'EN_COURS': return 'En cours';
      case 'ACCEPTEE': return 'Acceptee';
      case 'REJETEE': return 'Rejetee';
      default: return s;
    }
  }
}
