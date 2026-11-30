import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/auth.service';
import { ToastService } from '../services/toast.service';

export const jwtInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  const toastService = inject(ToastService);

  const token = authService.getToken();

  const authReq = token
    ? req.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`
        }
      })
    : req;

  return next(authReq).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 401) {
        toastService.show('Sesión expirada o no autorizada. Inicia sesión nuevamente.', 'error');
        authService.logout();
        router.navigate(['/login']);
      } else if (error.status === 403) {
        toastService.show('No tienes permisos para realizar esta acción.', 'error');
      } else if (error.status === 404) {
        toastService.show('El recurso solicitado no fue encontrado.', 'error');
      } else if (error.status >= 500) {
        toastService.show('Error interno del servidor. Intenta nuevamente más tarde.', 'error');
      }

      return throwError(() => error);
    })
  );
};
