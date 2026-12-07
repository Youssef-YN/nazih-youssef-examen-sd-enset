import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { DatePipe } from '@angular/common';

@Component({
  imports: [FormsModule, DatePipe],
  selector: 'app-virements',
  styleUrl: './virements.component.css',
  templateUrl: './virements.component.html',
})
export class Virements implements OnInit {
  virements: any;
  virement: any = { beneficiaireId: '', ribSource: '', montant: 0, description: '', type: 'NORMAL' };
  message = '';

  constructor(private http: HttpClient) {
  }

  ngOnInit(): void {
    this.charger();
  }

  charger() {
    this.http.get('http://localhost:8888/VIREMENT-SERVICE/query/virement/all').subscribe({
      next: data => this.virements = data,
      error: err => this.message = 'Erreur de chargement'
    });
  }

  creer() {
    this.http.post('http://localhost:8888/VIREMENT-SERVICE/commands/virement/creer', this.virement, { responseType: 'text' }).subscribe({
      next: id => {
        this.message = 'Virement créé : ' + id;
        this.virement = { beneficiaireId: '', ribSource: '', montant: 0, description: '', type: 'NORMAL' };
        setTimeout(() => this.charger(), 500);
      },
      error: err => this.message = err.error
    });
  }

  changerEtat(virementId: string, etat: string) {
    this.http.put('http://localhost:8888/VIREMENT-SERVICE/commands/virement/etat', { virementId, etat }, { responseType: 'text' }).subscribe({
      next: () => {
        this.message = 'Virement ' + virementId + ' : ' + etat;
        setTimeout(() => this.charger(), 500);
      },
      error: err => this.message = err.error
    });
  }
}
