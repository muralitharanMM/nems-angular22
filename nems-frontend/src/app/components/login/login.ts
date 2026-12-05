import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {

  private authService = inject(AuthService);
  private router = inject(Router);

  username = signal('');
  password = signal('');

  errorMessage = signal('');
  loading = signal(false);

  onLogin(): void {

    this.errorMessage.set('');
    this.loading.set(true);

    this.authService.login({
      username: this.username(),
      password: this.password()
    }).subscribe({
      next: (response) => {
        console.log('Login successful:', response.username);

        this.loading.set(false);

        this.router.navigate(['/network-elements']);
      },
      error: (error) => {
        console.error('Login failed', error);

        this.errorMessage.set(
          error.error?.message || 'Invalid username or password'
        );

        this.loading.set(false);
      }
    });
  }
}