import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router } from '@angular/router';
import { TokenService } from '../../core/services/token.service';

@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {

  constructor(
    private tokenService: TokenService,
    private router: Router
  ) {}

  canActivate(route: ActivatedRouteSnapshot): boolean {

    const expectedRole = route.data['role']; // ROLE_USER / ROLE_ADMIN
    const userRole = this.tokenService.getUserRole(); // ROLE_USER

    console.log('ROLE GUARD:', { expectedRole, userRole });

    if (!userRole) {
      this.router.navigate(['/auth/login']);
      return false;
    }

    // Normalize role
    const normalizedRole =
      userRole.startsWith('ROLE_') ? userRole : `ROLE_${userRole}`;

    if (normalizedRole === expectedRole) {
      return true;
    }

    this.router.navigate(['/loans']);
    return false;
  }
}
