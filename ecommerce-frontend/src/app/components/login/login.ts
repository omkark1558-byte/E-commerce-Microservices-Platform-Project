import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {
  isLoginMode: boolean = true; // true = Login, false = Register

  credentials = {
    username: '',
    password: '',
    fullName: ''
  };

  errorMessage: string = '';
  successMessage: string = '';
  loading: boolean = false;

  constructor(private authService: AuthService, private router: Router) {}

  toggleMode(): void {
    this.isLoginMode = !this.isLoginMode;
    this.errorMessage = '';
    this.successMessage = '';
  }

  onSubmit(): void {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    if (this.isLoginMode) {
      // Login API Call
      this.authService.login(this.credentials).subscribe({
        next: (response: any) => {
          this.loading = false;
          this.successMessage = 'Login successful! Redirecting...';
          setTimeout(() => {
            this.router.navigate(['/']); // Redirect to Home page
          }, 800);
        },
        error: (err) => {
          this.loading = false;
          this.errorMessage = err.error?.message || 'Invalid username or password. Please try again.';
        }
      });
    } else {
      // Register API Call
      this.authService.register(this.credentials).subscribe({
        next: (response: any) => {
          this.loading = false;
          this.successMessage = 'Account created successfully! Please log in.';
          this.isLoginMode = true; // Switch back to login mode after successful registration
        },
        error: (err) => {
          this.loading = false;
          this.errorMessage = err.error?.message || 'Registration failed. Please try again.';
        }
      });
    }
  }
}
