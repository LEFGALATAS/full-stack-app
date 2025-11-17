import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterModule],
  template: `
    <h1>Home Page</h1>
    <ul>
      <li><a routerLink="/countries-list">Countries List</a></li>
      <li><a routerLink="/countries-stats">Countries Stats</a></li>
      <li><a routerLink="/continents-regions-stats">Continents & Regions Stats</a></li>
    </ul>
  `,
  styleUrls:['./home.component.css']
})
export class HomeComponent {}
