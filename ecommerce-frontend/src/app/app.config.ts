import { ApplicationConfig, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { routes } from './app.routes';
import { authInterceptor } from './services/auth.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [
    // main.ts mein zone.js import hai, isliye zone change detection on rakho
    // (isse login popup ke error/loading jaise changes screen par turant dikhte hain)
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    // PURANA hardcoded Basic 'admin:password123' interceptor hata diya.
    // Ab har /api request par login ka JWT token lagta hai.
    provideHttpClient(withInterceptors([authInterceptor]))
  ]
};
