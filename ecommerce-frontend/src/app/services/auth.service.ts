import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

export interface AuthResponse {
  token: string;
  fullName: string;
  username: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  // Relative URL: proxy.conf.json is "/api" ko gateway (localhost:8080) par bhej deta hai
  private readonly api = '/api/auth';
  private readonly KEY = 'shopluxe_auth';

  user: { fullName: string; username: string } | null = null;
  token: string | null = null;

  constructor(private http: HttpClient) {
    try {
      const saved = localStorage.getItem(this.KEY);
      if (saved) {
        const s = JSON.parse(saved);
        this.token = s.token;
        this.user = { fullName: s.fullName, username: s.username };
      }
    } catch {
      /* corrupted storage ko ignore karo */
    }
  }

  get isLoggedIn(): boolean {
    return !!this.token;
  }

  register(body: { fullName: string; username: string; password: string }): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.api}/register`, body).pipe(tap(r => this.save(r)));
  }

  login(body: { username: string; password: string }): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.api}/login`, body).pipe(tap(r => this.save(r)));
  }

  logout(): void {
    this.token = null;
    this.user = null;
    localStorage.removeItem(this.KEY);
  }

  private save(r: AuthResponse): void {
    this.token = r.token;
    this.user = { fullName: r.fullName, username: r.username };
    localStorage.setItem(this.KEY, JSON.stringify(r));
  }
}
