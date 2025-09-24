import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { catchError, tap } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { environment } from '../../../environment';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly baseUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}
  get<T>(url: string) {
    const full = this.baseUrl + url;
    console.log('[ApiService] GET ->', full);
    return this.http.get<T>(full).pipe(
      tap((res) => console.log('[ApiService] GET res ->', full, res)),
      catchError((err) => {
        console.error('[ApiService] GET error ->', full, err);
        return throwError(() => err);
      })
    );
  }
  post<T>(url: string, body: any) {
    return this.http.post<T>(`${this.baseUrl}${url}`, body);
  }
}
