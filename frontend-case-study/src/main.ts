import { bootstrapApplication } from '@angular/platform-browser';
import { provideRouter } from '@angular/router';
import { importProvidersFrom } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { AppComponent } from './app/app.component';
import { HomeComponent } from './app/pages/home/home.component';
import { CountriesListComponent } from './app/pages/countries-list/countries-list.component';
import { CountryLanguagesComponent } from './app/pages/country-languages/country-languages.component';
import { CountriesStatsComponent } from './app/pages/countries-stats/countries-stats.component';
import { ContinentsRegionsStatsComponent } from './app/pages/continents-regions-stats/continents-regions-stats.component';

bootstrapApplication(AppComponent, {
  providers: [
    importProvidersFrom(HttpClientModule,FormsModule),
    provideRouter([
      { path: '', redirectTo: 'home', pathMatch: 'full' },
      { path: 'home', component: HomeComponent },
      { path: 'countries-list', component: CountriesListComponent },
      { path: 'country-languages/:code2', component: CountryLanguagesComponent },
      { path: 'countries-stats', component: CountriesStatsComponent },
      { path: 'continents-regions-stats', component: ContinentsRegionsStatsComponent },
      { path: '**', redirectTo: 'home' }
    ])
  ]
});
