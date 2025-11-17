import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { RouterModule } from '@angular/router';

interface CountryStats {
  countryId: number;
  name: string;
  countryCode3: string;
  year: number;
  population: number;
  gdp: number;
}

@Component({
  selector: 'app-countries-stats',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './countries-stats.component.html',
  styleUrls: ['./countries-stats.component.css']
})
export class CountriesStatsComponent implements OnInit {

  countriesStats: CountryStats[] = [];
  loading = false;
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.fetchCountriesStats();
  }

  fetchCountriesStats(): void {
    this.loading = true;
    this.error = '';
    this.http.get<CountryStats[]>('http://localhost:8080/api/countries/max-gdp-per-capita')
      .subscribe({
        next: (data) => {
          this.countriesStats = data;
          this.loading = false;
        },
        error: (err) => {
          this.error = 'Failed to load data';
          console.error(err);
          this.loading = false;
        }
      });
  }
}
