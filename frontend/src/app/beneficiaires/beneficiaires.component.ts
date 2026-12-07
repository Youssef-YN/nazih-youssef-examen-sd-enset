import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule],
  selector: 'app-beneficiaires',
  styleUrl: './beneficiaires.component.css',
  templateUrl: './beneficiaires.component.html',
})
export class Beneficiaires implements OnInit {
  beneficiaires: any;
  keyword = '';
  beneficiaire: any = { nom: '', prenom: '', rib: '', type: 'PHYSIQUE' };
  message = '';

  constructor(private http: HttpClient) {
  }

  ngOnInit(): void {
    this.chercher();
  }

  chercher() {
    this.http.get('http://localhost:8888/BENEFICIAIRE-SERVICE/query/beneficiaire/all?keyword=' + this.keyword).subscribe({
      next: data => this.beneficiaires = data,
      error: err => this.message = 'Erreur de chargement'
    });
  }

  creer() {
    this.http.post('http://localhost:8888/BENEFICIAIRE-SERVICE/commands/beneficiaire/creer', this.beneficiaire, { responseType: 'text' }).subscribe({
      next: id => {
        this.message = 'Bénéficiaire créé : ' + id;
        this.beneficiaire = { nom: '', prenom: '', rib: '', type: 'PHYSIQUE' };
        setTimeout(() => this.chercher(), 500);
      },
      error: err => this.message = err.error
    });
  }
}
