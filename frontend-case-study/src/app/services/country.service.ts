import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Country {
  id: number;
  name: string;
  area: number;
  nationalDay: string; 
  code2: string;
  code3: string;
  region: Region | null;
}

export interface Region {
  id: number;
  name: string;
}


export interface LanguagesResponse {
  countryId: number;
  languages: string[];
}

@Injectable({
  providedIn: 'root' 
})
export class CountryService {
  private apiUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getCountries(): Observable<Country[]> {
    return this.http.get<Country[]>(`${this.apiUrl}/countries`);
  }

  getLanguages(countryId: number): Observable<LanguagesResponse> {
    return this.http.get<LanguagesResponse>(
      `${this.apiUrl}/countries/${countryId}/languages`
    );
  }
}
