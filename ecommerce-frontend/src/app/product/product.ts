import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../services/product';
import { Product, PageResponse } from '../services/product.model';

@Component({
  selector: 'app-product',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product.html',
  styleUrls: ['./product.css']
})
export class ProductComponent implements OnInit {
  products: Product[] = [];
  currentPage: number = 0;
  pageSize: number = 8;
  totalPages: number = 0;
  totalPagesArray: number[] = [];

  constructor(private productService: ProductService) {}

  ngOnInit(): void {
    this.loadProducts(0);
  }

  loadProducts(page: number): void {
    this.productService.getProducts(page, this.pageSize).subscribe({
      next: (response: PageResponse<Product>) => {
        this.products = response.content;
        this.currentPage = response.number;
        this.totalPages = response.totalPages;
        this.totalPagesArray = Array(this.totalPages).fill(0).map((x, i) => i);
      },
      error: (err) => console.error('Error loading products:', err)
    });
  }

  changePage(page: number): void {
    if (page >= 0 && page < this.totalPages) {
      this.loadProducts(page);
    }
  }

  syncProducts(): void {
    this.productService.syncAmazonProducts('electronics').subscribe({
      next: () => {
        alert('Amazon Products Synced Successfully!');
        this.loadProducts(0);
      },
      error: (err) => console.error('Sync failed:', err)
    });
  }
}
