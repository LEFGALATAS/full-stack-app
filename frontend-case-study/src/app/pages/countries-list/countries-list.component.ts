import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { CountryService, Country } from '../../services/country.service';

@Component({
  selector: 'app-countries-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './countries-list.component.html',
  styleUrls:['./countries-list.component.css']
})
export class CountriesListComponent implements OnInit {
  countries: Country[] = [];

  constructor(private countryService: CountryService, private router: Router) {}

  ngOnInit(): void {
    this.countryService.getCountries().subscribe({
      next: (data) => (this.countries = data),
      error: (err) => console.error('Error fetching countries', err)
    });
  }

  goToLanguages(country: Country) {
    this.router.navigate(['/country-languages', country.id]);
  }
}

