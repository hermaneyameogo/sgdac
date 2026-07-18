# CAHIER DES CHARGES
## Plateforme Web de Gestion des Autorisations d'Absence et des Congés
### Système : SGDAC — Direction Générale des Systèmes d'Information (DGSI)

> **Ministère de l'Économie et des Finances (MEF) — Burkina Faso**  
> Version : 1.0 | Date : Juillet 2026

---

## Table des matières

1. [Présentation du projet](#1-présentation-du-projet)
2. [Structure organisationnelle](#2-structure-organisationnelle-de-la-dgsi)
3. [Profils utilisateurs](#3-profils-utilisateurs)
4. [Authentification et sécurité](#4-authentification-et-sécurité)
5. [Workflows de validation](#5-workflows-de-validation)
6. [Fonctionnalités de la plateforme](#6-fonctionnalités-de-la-plateforme)
7. [Architecture technique](#7-architecture-technique)
8. [Formulaires de demande](#8-formulaires-de-demande)
9. [Interfaces principales](#9-interfaces-principales)
10. [Contraintes non fonctionnelles](#10-contraintes-non-fonctionnelles)
11. [Annexe — Tableau récapitulatif des workflows](#annexe--tableau-récapitulatif-des-workflows)

---

## 1. Présentation du projet

### 1.1 Contexte

La Direction Générale des Systèmes d'Information (DGSI) est une structure relevant du Ministère de l'Économie et des Finances (MEF) du Burkina Faso. Dans le cadre de la modernisation de sa gestion administrative, la DGSI souhaite mettre en place une plateforme web dénommée **SGDAC** (Système de Gestion des Demandes d'Autorisation et de Congés).

Cette plateforme a pour objectif de digitaliser et d'automatiser le processus de traitement des demandes d'autorisation d'absence et des demandes de congés des agents de la DGSI, en remplaçant les procédures manuelles par un système numérique fiable, traçable et efficace.

### 1.2 Objectifs

- Digitaliser le circuit de validation des demandes d'absence et de congés
- Réduire les délais de traitement grâce à une transmission automatique entre les acteurs
- Assurer la traçabilité complète de chaque demande avec horodatage
- Offrir une visibilité en temps réel sur l'état des demandes
- Faciliter la gestion administrative des ressources humaines

### 1.3 Périmètre

La plateforme couvre l'ensemble des agents de la DGSI, organisés en directions, services et structures d'appui, ainsi que les acteurs externes au MEF impliqués dans la chaîne de validation (DRH, SG, Ministre).

---

## 2. Structure organisationnelle de la DGSI

### 2.1 Organigramme

#### Direction Générale (DG) — Entités rattachées directement
- Secrétariat Général (SG)
- Cellule d'Appui Technique (CAT)
- Responsable Qualité (RQ)
- Responsable Sécurité du Système d'Information (RSSI)
- Urbaniste du Système d'Information (USI)

#### Direction de la Formation et du Support (DFS)
- Service Support Technique (SST)
- Service Formation des Utilisateurs (SFU)

#### Direction des Réseaux et Systèmes (DRS)
- Service des Infrastructures de Communication (SIC)
- Service Gestion des Systèmes (SGS)
- Service Équipements Informatiques (SEI)
- Service Collaboration Électronique (SEC)

#### Direction de l'Ingénierie Logicielle et de l'Exploitation (DLE)
- Service Développement des Applications (SDA)
- Service Exploitation des Applications (SEA)

#### Direction des Prestations Externes (DPE)
- Service Assistance et Traitement (SAT)
- Service Relation Clientèle (SRC)

#### Structures d'Appui (rattachées directement à la DG)
- Cellule du Contrôle Interne et de Suivi-Évaluation (CCI-SE)
- Service des Ressources Humaines (SRH)
- Service Financier et du Matériel (SFM)
- Service de la Communication et des Relations Publiques (SCRP)
- Service des Archives et de la Documentation (SAD)

### 2.2 Règles organisationnelles

- Chaque direction est sous l'autorité d'un Directeur
- Chaque service est sous l'autorité d'un Chef de service
- Chaque agent appartient à un service
- Les directeurs n'appartiennent pas à un service
- Les entités rattachées à la DG et les Structures d'Appui sont directement sous l'autorité du Directeur Général
- Les Structures d'Appui n'ont pas de directeur ; leurs services sont directement rattachés à la DG

---

## 3. Profils utilisateurs

### 3.1 Liste des profils

| Profil | Abréviation | Description |
|--------|-------------|-------------|
| Agent | — | Agent de base appartenant à un service |
| Chef de service | CS | Responsable d'un service |
| Directeur | DIR | Responsable d'une direction (DFS, DRS, DLE, DPE) |
| Directeur Général | DG | Directeur Général de la DGSI |
| Responsable des Ressources Humaines | SRH | Chef du Service RH (Structures d'Appui) |
| Directrice des Ressources Humaines | DRH | DRH du MEF (externe DGSI) |
| Secrétaire Général | SG | SG du MEF (externe DGSI) |
| Ministre | — | Ministre de l'Économie et des Finances |
| Administrateur | Admin | Administrateur de la plateforme |

> **Note importante :** Le Secrétaire Général (SG) et la Directrice des Ressources Humaines (DRH) intervenant dans les workflows de validation sont des acteurs **externes à la DGSI**, rattachés au MEF.

### 3.2 Informations par utilisateur

| Champ | Type | Obligatoire |
|-------|------|-------------|
| Nom | Texte | Oui |
| Prénom | Texte | Oui |
| Sexe | M / F | Oui |
| Matricule | Texte unique | Oui |
| Direction | Liste (selon profil) | Selon profil |
| Service | Liste (selon profil) | Selon profil |
| Numéro de téléphone | Texte | Oui |
| Adresse mail | Email unique | Oui |
| Profil | Liste des profils | Oui |

**Règles de remplissage selon le profil :**
- **Agent** : Direction + Service obligatoires
- **Chef de service** : Direction + Service obligatoires
- **Directeur** : Direction obligatoire, pas de service
- **DG, SRH, DRH, SG, Ministre, Admin** : ni direction ni service

---

## 4. Authentification et sécurité

### 4.1 Mécanisme de connexion

L'authentification se fait via un **login (adresse mail)** et un **mot de passe classique**. Les comptes sont créés par l'administrateur de la plateforme.

### 4.2 Gestion des mots de passe

- L'administrateur définit un mot de passe initial lors de la création du compte
- L'utilisateur peut modifier son mot de passe après connexion
- Une fonctionnalité de réinitialisation de mot de passe est disponible
- Les mots de passe sont stockés de manière sécurisée (hachage **bcrypt**)

### 4.3 Sécurité

- Authentification par token **JWT**
- Gestion des sessions avec expiration automatique
- Contrôle d'accès basé sur les rôles (**RBAC**)
- Chaque profil n'a accès qu'aux fonctionnalités qui lui sont assignées

---

## 5. Workflows de validation

### 5.1 États d'une demande

| État | Couleur | Description |
|------|---------|-------------|
| **SOUMISE** | ⚫ Noir | Demande soumise par l'agent, en attente de traitement |
| **EN COURS** | 🔵 Bleu | Demande en cours de traitement dans la chaîne de validation |
| **ACCEPTÉE** | 🟢 Vert | Demande acceptée par le validateur concerné |
| **REJETÉE** | 🔴 Rouge | Demande rejetée à une étape de la chaîne |

### 5.2 Demande d'Autorisation d'Absence (AA)

> **Durée maximale : 3 jours**  
> **Champs requis :** nombre de jours, date de début, date de fin, motif

---

#### 5.2.1 AA — Directions DFS, DRS, DLE, DPE — Profil Agent

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Agent | Soumet la demande | SOUMISE | — |
| 2 | Chef de service | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | SRH | Accepte ou Rejette (si CS accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 4 | Directeur | Accepte ou Rejette (si SRH accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.2.2 AA — Directions DFS, DRS, DLE, DPE — Profil Chef de service

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Chef de service | Soumet la demande | SOUMISE | — |
| 2 | SRH | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | Directeur | Accepte ou Rejette (si SRH accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.2.3 AA — Directions DFS, DRS, DLE, DPE — Profil Directeur

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Directeur | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.2.4 AA — Entités rattachées à la DG (SG, CAT, RQ, RSSI, USI)

> Tous les agents de ces entités sont traités comme des agents simples, sans notion de service ou de direction.

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Agent | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.2.5 AA — Structures d'Appui (CCI-SE, SRH, SFM, SCRP, SAD) — Profil Agent

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Agent | Soumet la demande | SOUMISE | — |
| 2 | Chef de service | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | DG | Accepte ou Rejette (si CS accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.2.6 AA — Structures d'Appui — Profil Chef de service

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Chef de service | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

### 5.3 Demande de Congés

> **Durée maximale : 30 jours**  
> **Champs requis :** nombre de jours, date de début, date de fin, zone de jouissance (pays)

---

#### 5.3.1 Congés — Directions DFS, DRS, DLE, DPE — Profil Agent et Chef de service

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Demandeur | Soumet la demande | SOUMISE | — |
| 2 | Directeur | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | DG | Accepte ou Rejette (si Directeur accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 4 | DRH (MEF) | Accepte ou Rejette (si DG accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 5 | SG (MEF) | Accepte ou Rejette (si DRH accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 6 | Ministre | Accepte ou Rejette (si SG accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.3.2 Congés — Directions DFS, DRS, DLE, DPE — Profil Directeur

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Directeur | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | DRH (MEF) | Accepte ou Rejette (si DG accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 4 | SG (MEF) | Accepte ou Rejette (si DRH accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 5 | Ministre | Accepte ou Rejette (si SG accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.3.3 Congés — Entités rattachées à la DG

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Agent | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | DRH (MEF) | Accepte ou Rejette (si DG accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 4 | SG (MEF) | Accepte ou Rejette (si DRH accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 5 | Ministre | Accepte ou Rejette (si SG accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

#### 5.3.4 Congés — Structures d'Appui — Profil Agent et Chef de service

| Étape | Acteur | Action | État demandeur | État validateur |
|-------|--------|--------|----------------|-----------------|
| 1 | Demandeur | Soumet la demande | SOUMISE | — |
| 2 | DG | Accepte ou Rejette | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 3 | DRH (MEF) | Accepte ou Rejette (si DG accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 4 | SG (MEF) | Accepte ou Rejette (si DRH accepte) | EN COURS / REJETÉE | ACCEPTÉE / REJETÉE |
| 5 | Ministre | Accepte ou Rejette (si SG accepte) | ACCEPTÉE / REJETÉE | ACCEPTÉE / REJETÉE |

---

### 5.4 Traitement d'une demande (Acceptation / Rejet)

Pour chaque action de validation, le système doit :

- Afficher un bouton **« Accepter »** et un bouton **« Rejeter »**
- Demander une confirmation via **SweetAlert2** avec un champ commentaire obligatoire
- Enregistrer l'**horodatage** (date et heure) de l'action
- Mettre à jour automatiquement les états chez le demandeur et le validateur
- Transmettre automatiquement la demande au prochain acteur de la chaîne si acceptée

---

## 6. Fonctionnalités de la plateforme

### 6.1 Fonctionnalités par profil

#### Administrateur
- Accès total à toutes les fonctionnalités de la plateforme
- Création, modification et suppression des comptes utilisateurs
- Gestion de l'organigramme (directions, services, structures d'appui)
- Consultation de toutes les demandes (tous agents, tous états)
- Réinitialisation des mots de passe

#### Agent / Chef de service / Directeur
- Soumettre une demande d'autorisation d'absence
- Soumettre une demande de congés
- Consulter l'état de ses propres demandes
- Filtrer ses demandes par état
- Consulter l'historique détaillé de chaque demande

#### Validateurs (CS, Directeur, DG, SRH, DRH, SG, Ministre)
- Consulter les demandes en attente de validation
- Accepter ou rejeter une demande avec commentaire obligatoire
- Filtrer les demandes par état
- Consulter l'historique des demandes traitées

### 6.2 Tableau de bord

- Affichage des demandes selon le profil connecté
- Filtrage par état : SOUMISE, EN COURS, ACCEPTÉE, REJETÉE
- Filtrage par type : Autorisation d'Absence / Congés
- Indicateurs visuels de couleur selon l'état
- Accès rapide aux demandes EN ATTENTE de traitement

### 6.3 Détail d'une demande

- Informations complètes du demandeur
- Détails de la demande (type, dates, motif/zone)
- Historique complet : chaque étape avec acteur, action, commentaire et horodatage
- État actuel de la demande

### 6.4 Identifiant de demande

Chaque demande reçoit automatiquement un identifiant unique selon le format :

```
TYPE-ANNÉE-NUMÉRO
Exemples :
  AA-2026-00001  →  Autorisation d'Absence
  CG-2026-00001  →  Congé
```

### 6.5 Horodatage

Le système enregistre automatiquement la date et l'heure pour chaque action :
- Soumission de la demande
- Acceptation à chaque étape
- Rejet à chaque étape

---

## 7. Architecture technique

### 7.1 Vue d'ensemble

L'application suit une **architecture monolithique** composée d'un frontend Angular et d'un backend Java Spring Boot communicant via une API REST sécurisée par JWT.

| Composant | Technologie | Détails |
|-----------|-------------|---------|
| Frontend | Angular | Dernière version stable |
| Backend | Java Spring Boot | API REST, Spring Security, Spring Data JPA |
| Base de données | PostgreSQL | Dernière version stable |
| Authentification | JWT | JSON Web Token, Spring Security |
| UI Framework | Bootstrap Sandstone | Thème Sandstone de Bootswatch |
| Alertes UI | SweetAlert2 | Confirmations, succès, erreurs, avertissements |

### 7.2 Frontend Angular

#### Exigences générales
- Interface moderne, épurée et professionnelle
- Design system cohérent (couleurs, typographie, composants UI harmonisés)
- **Couleurs principales :** bleu et orange sur fond blanc
- Responsive design (mobile-first) : smartphones, tablettes et desktops
- Accessibilité : conformité WCAG 2.1 niveau AA
- Performance : lazy loading des modules Angular, optimisation des assets
- **Barre de navigation horizontale** en haut de l'écran
- Feedback utilisateur : loaders, toasts, confirmations, animations subtiles
- Utiliser le **thème Sandstone** de Bootstrap

#### Structure des composants
- Chaque composant Angular doit avoir **3 fichiers** : `.ts`, `.html`, `.scss`
- Utiliser **SweetAlert2** pour tous les messages d'alerte (succès, erreur, avertissement, confirmation)

### 7.3 Backend Spring Boot

#### Structure des packages (base : `dgsi.sgdac`)

```
dgsi.sgdac
├── web.rest        → Fichiers Resource avec les endpoints REST
├── service         → Services métiers et logique de traitement
├── repository      → Interfaces JPA Repository
├── model           → Entités JPA et enums
├── security        → Configuration Spring Security et JWT
├── exception       → Gestion centralisée des exceptions
└── dto             → Objets de transfert de données (DTO)
```

#### Bonnes pratiques
- Séparation stricte des couches (Controller / Service / Repository)
- Utilisation de DTOs pour les échanges API
- Gestion centralisée des exceptions avec des messages d'erreur clairs
- Validation des données entrantes (`@Valid`, `@NotNull`, etc.)
- Documentation API (Swagger / OpenAPI)
- Logs applicatifs pour audit et débogage

---

## 8. Formulaires de demande

### 8.1 Demande d'Autorisation d'Absence

| Champ | Type | Contrainte |
|-------|------|------------|
| Nombre de jours souhaité | Nombre entier | Obligatoire, **max 3 jours** |
| Date de début | Date | Obligatoire, >= date du jour |
| Date de fin | Date | Obligatoire, >= date de début |
| Motif | Texte long | Obligatoire |

### 8.2 Demande de Congés

| Champ | Type | Contrainte |
|-------|------|------------|
| Nombre de jours souhaité | Nombre entier | Obligatoire, **max 30 jours** |
| Date de début | Date | Obligatoire, >= date du jour |
| Date de fin | Date | Obligatoire, >= date de début |
| Zone de jouissance | Texte (pays) | Obligatoire |

---

## 9. Interfaces principales

### 9.1 Page de connexion
- Formulaire login (email) + mot de passe
- Lien « Mot de passe oublié »
- Logo et identité visuelle DGSI

### 9.2 Tableau de bord (après connexion)
- Boutons d'accès rapide : **« Nouvelle autorisation d'absence »** et **« Nouvelle demande de congés »**
- Liste des demandes avec filtres par état et par type
- Indicateurs de couleur selon l'état de chaque demande
- Pour les validateurs : section dédiée **« Demandes en attente de validation »**

### 9.3 Interface de validation
- Détail complet de la demande
- Bouton **« Accepter »** (vert) — déclenche confirmation SweetAlert2 avec commentaire obligatoire
- Bouton **« Rejeter »** (rouge) — déclenche confirmation SweetAlert2 avec commentaire obligatoire
- Historique des validations précédentes

### 9.4 Interface d'administration
- Gestion des utilisateurs : création, modification, désactivation
- Gestion de l'organigramme : directions, services, structures
- Vue globale de toutes les demandes

---

## 10. Contraintes non fonctionnelles

### 10.1 Sécurité
- Authentification obligatoire pour accéder à toute page
- Contrôle d'accès strict selon le profil (RBAC)
- Tokens JWT avec expiration
- Mots de passe hachés (bcrypt)
- Protection contre les injections SQL et XSS

### 10.2 Performance
- Chargement des pages en moins de 3 secondes
- Lazy loading des modules Angular
- Pagination des listes de demandes

### 10.3 Disponibilité
- La plateforme doit être accessible en heures ouvrables (7h–18h)
- Sauvegarde régulière de la base de données

### 10.4 Accessibilité
- Conformité WCAG 2.1 niveau AA
- Navigation clavier complète
- Contrastes de couleur respectés
- Labels sur tous les champs de formulaire

---

## Annexe — Tableau récapitulatif des workflows

| Type de demande | Entité / Profil | Chaîne de validation |
|-----------------|-----------------|----------------------|
| Autorisation d'Absence | Directions — Agent | CS → SRH → Directeur |
| Autorisation d'Absence | Directions — Chef de service | SRH → Directeur |
| Autorisation d'Absence | Directions — Directeur | DG |
| Autorisation d'Absence | Entités DG (tous profils) | DG |
| Autorisation d'Absence | Structures d'Appui — Agent | CS → DG |
| Autorisation d'Absence | Structures d'Appui — Chef de service | DG |
| Congés | Directions — Agent / Chef de service | Directeur → DG → DRH → SG → Ministre |
| Congés | Directions — Directeur | DG → DRH → SG → Ministre |
| Congés | Entités DG (tous profils) | DG → DRH → SG → Ministre |
| Congés | Structures d'Appui — Agent / Chef de service | DG → DRH → SG → Ministre |

---

*— Fin du document —*
