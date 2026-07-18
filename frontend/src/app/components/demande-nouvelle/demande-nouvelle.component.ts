import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { AuthService } from '../../services/auth.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-demande-nouvelle',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './demande-nouvelle.component.html',
  styleUrls: ['./demande-nouvelle.component.scss']
})
export class DemandeNouvelleComponent implements OnInit {
  typeDemande = '';
  nombreJours: number | null = null;
  dateDebut = '';
  dateFin = '';
  motif = '';
  zoneJouissance = '';
  loading = false;
  maxJours = 3;
  today = new Date().toISOString().split('T')[0];

  constructor(
    private apiService: ApiService,
    private authService: AuthService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.typeDemande = this.router.url.includes('nouvelle-cg') ? 'CG' : 'AA';
    this.maxJours = this.typeDemande === 'AA' ? 3 : 30;
  }

  onSubmit(): void {
    if (!this.nombreJours || !this.dateDebut || !this.dateFin) {
      Swal.fire('Attention', 'Veuillez remplir tous les champs obligatoires', 'warning');
      return;
    }

    if (this.typeDemande === 'AA' && !this.motif) {
      Swal.fire('Attention', 'Le motif est obligatoire pour une autorisation d\'absence', 'warning');
      return;
    }

    if (this.typeDemande === 'CG' && !this.zoneJouissance) {
      Swal.fire('Attention', 'La zone de jouissance est obligatoire pour une demande de congés', 'warning');
      return;
    }

    if (this.nombreJours > this.maxJours) {
      Swal.fire('Attention', `Le nombre de jours ne peut pas dépasser ${this.maxJours} jours`, 'warning');
      return;
    }

    Swal.fire({
      title: 'Confirmer la demande',
      html: `<p>Voulez-vous soumettre cette <strong>${this.typeDemande === 'AA' ? 'autorisation d\'absence' : 'demande de congés'}</strong> ?</p>`,
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#1a237e',
      cancelButtonColor: '#6c757d',
      confirmButtonText: 'Soumettre',
      cancelButtonText: 'Annuler'
    }).then((result) => {
      if (result.isConfirmed) {
        this.loading = true;
        this.apiService.creerDemande({
          typeDemande: this.typeDemande,
          nombreJours: this.nombreJours!,
          dateDebut: this.dateDebut,
          dateFin: this.dateFin,
          motif: this.motif || undefined,
          zoneJouissance: this.zoneJouissance || undefined
        }).subscribe({
          next: (demande) => {
            this.loading = false;
            Swal.fire('Succès', `Demande ${demande.identifiant} soumise avec succès`, 'success');
            this.router.navigate(['/demandes', demande.id]);
          },
          error: (err) => {
            this.loading = false;
            Swal.fire('Erreur', err.error?.message || 'Erreur lors de la soumission', 'error');
          }
        });
      }
    });
  }

  calculerDateFin(): void {
    if (this.dateDebut && this.nombreJours) {
      const debut = new Date(this.dateDebut);
      debut.setDate(debut.getDate() + this.nombreJours - 1);
      this.dateFin = debut.toISOString().split('T')[0];
    }
  }
}
