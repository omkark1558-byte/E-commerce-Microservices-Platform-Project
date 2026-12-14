import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login-modal',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login-modal.html',
  styleUrls: ['./login-modal.css']
})
export class LoginModalComponent {
  username = '';
  password = '';

  @Output() loginSuccess = new EventEmitter<void>();
  @Output() close = new EventEmitter<void>();

  constructor(private authService: AuthService) {}

  onLogin() {
    this.authService.login({ username: this.username, password: this.password }).subscribe({
      next: (res) => {
        alert("Login Successful!");
        this.loginSuccess.emit();
      },
      error: (err) => {
        console.error(err);
        alert("Invalid Username or Password! Kripya sahi credentials dalein.");
      }
    });
  }
}
