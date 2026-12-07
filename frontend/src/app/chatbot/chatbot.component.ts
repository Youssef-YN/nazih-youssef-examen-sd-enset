import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule],
  selector: 'app-chatbot',
  styleUrl: './chatbot.component.css',
  templateUrl: './chatbot.component.html',
})
export class Chatbot {
  question = '';
  reponse = '';
  chargement = false;

  constructor(private http: HttpClient) {
  }

  envoyer() {
    this.chargement = true;
    this.reponse = '';
    this.http.get('http://localhost:8888/CHAT-BOT-SERVICE/chat', { params: { query: this.question }, responseType: 'text' }).subscribe({
      next: data => {
        this.reponse = data;
        this.chargement = false;
      },
      error: err => {
        this.reponse = 'Erreur : assistant indisponible';
        this.chargement = false;
      }
    });
  }
}
