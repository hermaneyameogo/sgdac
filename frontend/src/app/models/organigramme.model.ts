export interface Direction {
  id?: number;
  nom: string;
  abbreviation: string;
  estDirection: boolean;
}

export interface Service {
  id?: number;
  nom: string;
  abbreviation: string;
  directionId?: number;
  directionNom?: string;
}
