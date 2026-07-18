import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';
import { adminGuard } from './guards/admin.guard';

export const routes: Routes = [
  {
    path: 'login',
    loadComponent: () => import('./components/login/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'dashboard',
    loadComponent: () => import('./components/dashboard/dashboard.component').then(m => m.DashboardComponent),
    canActivate: [authGuard]
  },
  {
    path: 'demandes/nouvelle-aa',
    loadComponent: () => import('./components/demande-nouvelle/demande-nouvelle.component').then(m => m.DemandeNouvelleComponent),
    canActivate: [authGuard]
  },
  {
    path: 'demandes/nouvelle-cg',
    loadComponent: () => import('./components/demande-nouvelle/demande-nouvelle.component').then(m => m.DemandeNouvelleComponent),
    canActivate: [authGuard]
  },
  {
    path: 'demandes/:id',
    loadComponent: () => import('./components/demande-detail/demande-detail.component').then(m => m.DemandeDetailComponent),
    canActivate: [authGuard]
  },
  {
    path: 'mes-demandes',
    loadComponent: () => import('./components/mes-demandes/mes-demandes.component').then(m => m.MesDemandesComponent),
    canActivate: [authGuard]
  },
  {
    path: 'validation',
    loadComponent: () => import('./components/validation/validation.component').then(m => m.ValidationComponent),
    canActivate: [authGuard]
  },
  {
    path: 'demandes-recues',
    loadComponent: () => import('./components/demandes-recues/demandes-recues.component').then(m => m.DemandesRecuesComponent),
    canActivate: [authGuard]
  },
  {
    path: 'admin/utilisateurs',
    loadComponent: () => import('./components/admin/admin-utilisateurs.component').then(m => m.AdminUtilisateursComponent),
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'admin/organigramme',
    loadComponent: () => import('./components/admin/admin-organigramme.component').then(m => m.AdminOrganigrammeComponent),
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'admin/demandes',
    loadComponent: () => import('./components/admin/admin-demandes.component').then(m => m.AdminDemandesComponent),
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'changer-mot-de-passe',
    loadComponent: () => import('./components/changer-mot-de-passe/changer-mot-de-passe.component').then(m => m.ChangerMotDePasseComponent),
    canActivate: [authGuard]
  },
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: '**', redirectTo: '/login' }
];
