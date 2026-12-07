import { Routes } from '@angular/router';
import { Beneficiaires } from './beneficiaires/beneficiaires.component';
import { Virements } from './virements/virements.component';
import { Chatbot } from './chatbot/chatbot.component';

export const routes: Routes = [
  { path: 'beneficiaires', component: Beneficiaires },
  { path: 'virements', component: Virements },
  { path: 'chatbot', component: Chatbot },
  { path: '', redirectTo: 'beneficiaires', pathMatch: 'full' }
];
