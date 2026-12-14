import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-contact',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './contact.html',
  styleUrl: './contact.css'
})
export class ContactComponent {
  contactForm = {
    fullName: '',
    email: '',
    subject: '',
    message: ''
  };

  successMessage: string = '';

  sendMessage(): void {
    if (!this.contactForm.fullName || !this.contactForm.email || !this.contactForm.message) {
      alert('Please fill in all required fields.');
      return;
    }

    // Simulate sending message
    this.successMessage = 'Thank you! Your message has been sent successfully.';

    // Reset form
    this.contactForm = { fullName: '', email: '', subject: '', message: '' };

    setTimeout(() => {
      this.successMessage = '';
    }, 4000);
  }
}
