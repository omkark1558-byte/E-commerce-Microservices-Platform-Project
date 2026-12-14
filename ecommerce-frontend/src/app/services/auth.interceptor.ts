import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { AuthService } from './auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const auth = inject(AuthService);
  const token = auth.token;

  // Token sirf apne backend (/api/...) ko bhejo, Amazon/3rd-party ko nahi
  const authReq =
    token && req.url.startsWith('/api')
      ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
      : req;

  return next(authReq).pipe(
    catchError(err => {
      // Token expire/invalid ho gaya to logout, taaki user dobara login kare
      if (err.status === 401 && token && !req.url.startsWith('/api/auth/')) {
        auth.logout();
      }
      return throwError(() => err);
    })
  );
};
