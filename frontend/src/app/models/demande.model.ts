export interface Demande {
  id?: number;
  identifiant?: string;
  typeDemande: string;
  nombreJours: number;
  dateDebut: string;
  dateFin: string;
  motif?: string;
  zoneJouissance?: string;
  statutDemandeur?: string;
  statutValidateur?: string;
  etapeCourante?: number;
  demandeurId?: number;
  demandeurNom?: string;
  demandeurPrenom?: string;
  demandeurMatricule?: string;
  demandeurEmail?: string;
  demandeurRole?: string;
  demandeurDirection?: string;
  demandeurService?: string;
  dateSoumission?: string;
}

export interface ValidationDTO {
  action: string;
  commentaire: string;
}

export interface HistoriqueValidation {
  id: number;
  validateurNom: string;
  validateurPrenom: string;
  validateurRole: string;
  action: string;
  commentaire: string;
  etape: number;
  dateAction: string;
}

export interface DashboardStats {
  totalDemandes: number;
  demandesSoumises: number;
  demandesEnCours: number;
  demandesAcceptees: number;
  demandesRejetees: number;
  demandesAA: number;
  demandesCG: number;
  demandesEnAttenteValidation: number;
}
