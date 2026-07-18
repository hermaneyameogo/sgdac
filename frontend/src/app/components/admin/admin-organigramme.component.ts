import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Direction, Service } from '../../models/organigramme.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-admin-organigramme',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-organigramme.component.html',
  styleUrls: ['./admin-organigramme.component.scss']
})
export class AdminOrganigrammeComponent implements OnInit {
  directions: Direction[] = [];
  services: Service[] = [];
  loading = true;
  showDirForm = false;
  showSvcForm = false;
  editingDirId: number | null = null;
  editingSvcId: number | null = null;
  dirForm: Direction = { nom: '', abbreviation: '', estDirection: true };
  svcForm: Service = { nom: '', abbreviation: '' };

  constructor(private apiService: ApiService) {}

  ngOnInit(): void { this.loadData(); }

  loadData(): void {
    this.apiService.getDirections().subscribe({
      next: (dirs) => { this.directions = dirs; this.loading = false; },
      error: () => { this.loading = false; }
    });
    this.apiService.getServices().subscribe({
      next: (svcs) => { this.services = svcs; }
    });
  }

  openDirForm(): void {
    this.dirForm = { nom: '', abbreviation: '', estDirection: true };
    this.editingDirId = null;
    this.showDirForm = true;
  }

  editDir(dir: Direction): void {
    this.dirForm = { ...dir };
    this.editingDirId = dir.id!;
    this.showDirForm = true;
  }

  saveDir(): void {
    const op = this.editingDirId
      ? this.apiService.updateDirection(this.editingDirId, this.dirForm)
      : this.apiService.createDirection(this.dirForm);
    op.subscribe({
      next: () => { this.showDirForm = false; this.loadData(); Swal.fire('Succès', 'Direction sauvegardée', 'success'); },
      error: (e) => Swal.fire('Erreur', e.error?.message, 'error')
    });
  }

  deleteDir(id: number): void {
    Swal.fire({ title: 'Supprimer cette direction ?', icon: 'warning', showCancelButton: true, confirmButtonColor: '#dc3545', confirmButtonText: 'Supprimer' })
      .then(r => { if (r.isConfirmed) this.apiService.deleteDirection(id).subscribe(() => { this.loadData(); Swal.fire('Supprimé', '', 'success'); }); });
  }

  openSvcForm(): void {
    this.svcForm = { nom: '', abbreviation: '' };
    this.editingSvcId = null;
    this.showSvcForm = true;
  }

  editSvc(svc: Service): void {
    this.svcForm = { ...svc };
    this.editingSvcId = svc.id!;
    this.showSvcForm = true;
  }

  saveSvc(): void {
    const op = this.editingSvcId
      ? this.apiService.updateService(this.editingSvcId, this.svcForm)
      : this.apiService.createService(this.svcForm);
    op.subscribe({
      next: () => { this.showSvcForm = false; this.loadData(); Swal.fire('Succès', 'Service sauvegardé', 'success'); },
      error: (e) => Swal.fire('Erreur', e.error?.message, 'error')
    });
  }

  deleteSvc(id: number): void {
    Swal.fire({ title: 'Supprimer ce service ?', icon: 'warning', showCancelButton: true, confirmButtonColor: '#dc3545', confirmButtonText: 'Supprimer' })
      .then(r => { if (r.isConfirmed) this.apiService.deleteService(id).subscribe(() => { this.loadData(); Swal.fire('Supprimé', '', 'success'); }); });
  }
}
