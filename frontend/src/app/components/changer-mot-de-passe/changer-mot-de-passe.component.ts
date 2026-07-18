import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { PasswordDTO } from '../../models/utilisateur.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-changer-mot-de-passe',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './changer-mot-de-passe.component.html',
  styleUrls: ['./changer-mot-de-passe.component.scss']
})
export class ChangerMotDePasseComponent {
  ancienMotDePasse = '';
  nouveauMotDePasse = '';
  confirmation = '';
  loading = false;

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit(): void {
    if (!this.ancienMotDePasse || !this.nouveauMotDePasse) {
      Swal.fire('Attention', 'Veuillez remplir tous les champs', 'warning');
      return;
    }
    if (this.nouveauMotDePasse !== this.confirmation) {
      Swal.fire('Attention', 'Les mots de passe ne correspondent pas', 'warning');
      return;
    }
    if (this.nouveauMotDePasse.length < 6) {
      Swal.fire('Attention', 'Le mot de passe doit contenir au moins 6 caractères', 'warning');
      return;
    }

    this.loading = true;
    this.authService.changerMotDePasse({
      ancienMotDePasse: this.ancienMotDePasse,
      nouveauMotDePasse: this.nouveauMotDePasse
    }).subscribe({
      next: () => {
        this.loading = false;
        Swal.fire('Succès', 'Mot de passe modifié avec succès', 'success');
        this.router.navigate(['/dashboard']);
      },
      error: (err) => {
        this.loading = false;
        Swal.fire('Erreur', err.error?.message || 'Erreur', 'error');
      }
    });
  }
}
