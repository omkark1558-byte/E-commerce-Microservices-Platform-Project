import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ProductService } from '../../services/product';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class HomeComponent implements OnInit {
  title = 'ecommerce-frontend';
  products: any[] = [];

  // Page state
  activePage: string = 'home';
  currentPage: number = 0;
  pageSize: number = 8;
  totalPages: number = 0;
  totalPagesArray: number[] = [];

  searchCategory: string = 'electronics';
  loading: boolean = false;
  message: string = '';

  // Details Modal
  selectedProduct: any = null;

  // Shopping Cart
  cart: any[] = [];
  isCartOpen: boolean = false;

  // Contact Us Popup Modal State
  showContactModal: boolean = false;
  homeContact = {
    fullName: '',
    email: '',
    subject: '',
    message: ''
  };
  contactSuccess: string = '';

  constructor(private productService: ProductService, public auth: AuthService) {}

  ngOnInit(): void {
    this.loadProducts(0);
  }

  navigateTo(pageName: string): void {
    this.activePage = pageName;
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  openContactModal(): void {
    this.showContactModal = true;
  }

  closeContactModal(): void {
    this.showContactModal = false;
    this.contactSuccess = '';
  }

  sendHomeMessage(): void {
    if (!this.homeContact.fullName || !this.homeContact.email || !this.homeContact.message) {
      alert('Please fill in all required fields.');
      return;
    }

    this.contactSuccess = 'Thank you! Your message has been sent successfully.';
    this.homeContact = {
      fullName: '',
      email: '',
      subject: '',
      message: ''
    };

    setTimeout(() => {
      this.closeContactModal();
    }, 2000);
  }

  loadProducts(page: number = 0): void {
    this.productService.getProducts(page, this.pageSize, this.searchCategory).subscribe({
      next: (response: any) => {
        if (Array.isArray(response)) {
          this.products = response;
        } else if (response && response.content && Array.isArray(response.content)) {
          this.products = response.content;
        } else if (response) {
          this.products = [response];
        } else {
          this.products = [];
        }

        this.currentPage = page;
        this.totalPages = response?.totalPages || 1;
        this.totalPagesArray = Array(this.totalPages).fill(0).map((x, i) => i);
      },
      error: (err) => {
        console.error('Error fetching products:', err);
        this.products = [];
      }
    });
  }

  changePage(page: number): void {
    if (page >= 0 && page < this.totalPages) {
      this.loadProducts(page);
    }
  }

  syncAmazon(): void {
    this.loading = true;
    this.message = 'Syncing products from Amazon... Please wait!';

    this.productService.syncAmazonProducts(this.searchCategory).subscribe({
      next: () => {
        this.loading = false;
        this.message = 'Products synced successfully from Amazon!';
        this.loadProducts(0);
      },
      error: (err) => {
        this.loading = false;
        if (err.status === 401) {
          this.message = '🔐 Please login to sync products.';
        } else {
          this.message = 'Error during sync: ' + (err.error?.message || err.message);
        }
      }
    });
  }

  openDetailsModal(product: any): void {
    this.selectedProduct = product;
  }

  closeDetailsModal(): void {
    this.selectedProduct = null;
  }

  toggleCart(): void {
    this.isCartOpen = !this.isCartOpen;
  }

  addToCart(product: any): void {
    const existingItem = this.cart.find(item => item.id === product.id);
    if (existingItem) {
      existingItem.quantityInCart = (existingItem.quantityInCart || 1) + 1;
    } else {
      this.cart.push({ ...product, quantityInCart: 1 });
    }
    alert(product.name + ' successfully added to cart! 🛍️');
  }

  removeFromCart(product: any): void {
    const index = this.cart.findIndex(item => item.id === product.id);
    if (index !== -1) {
      if (this.cart[index].quantityInCart > 1) {
        this.cart[index].quantityInCart -= 1;
      } else {
        this.cart.splice(index, 1);
      }
    }
  }

  get cartItemCount(): number {
    return this.cart.reduce((total, item) => total + item.quantityInCart, 0);
  }

  get cartTotalPrice(): number {
    return this.cart.reduce((total, item) => total + ((item.price || 0) * item.quantityInCart), 0);
  }

  logout(): void {
    this.auth.logout();
  }

  proceedToCheckout(): void {
    if (!this.auth.isLoggedIn) {
      this.isCartOpen = false;
      alert('Please login to checkout.');
      return;
    }
    alert('✅ Logged in as ' + this.auth.user?.username + '. Checkout flow initiated!');
  }
}
