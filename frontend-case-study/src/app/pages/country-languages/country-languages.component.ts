import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { CountryService, LanguagesResponse } from '../../services/country.service';

@Component({
  selector: 'app-country-languages',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './country-languages.component.html',
  styleUrls: ['./country-languages.component.css']
})
export class CountryLanguagesComponent implements OnInit {

  languages: string[] = [];
  countryId!: number;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private countryService: CountryService
  ) {}

  ngOnInit(): void {
    this.countryId = Number(this.route.snapshot.paramMap.get('code2'));

    this.countryService.getLanguages(this.countryId).subscribe({
      next: (res: LanguagesResponse) => {
        this.languages = res.languages;
      },
      error: (err) => console.error('Error fetching languages', err)
    });
  }

  goBack() {
    this.router.navigate(['/countries-list']);
  }
}
