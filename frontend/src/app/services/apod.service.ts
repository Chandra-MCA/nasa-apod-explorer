import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ApodService {
  constructor(private http: HttpClient) {}

  today(): Observable<any> {
    return this.http.get('/api/apod/today');
  }

  byDate(date: string): Observable<any> {
    return this.http.get('/api/apod', { params: { date } });
  }

  recent(count = 12): Observable<any> {
    return this.http.get('/api/apod/recent', { params: { count: String(count) } });
  }

  range(start: string, end: string): Observable<any> {
    return this.http.get('/api/apod/range', { params: { start, end } });
  }
}
