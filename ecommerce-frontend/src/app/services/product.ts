import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Product, PageResponse } from './product.model';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  // API Gateway (proxy.conf.json se /api -> localhost:8080) ke through jaata hai
  private baseUrl = '/api/products';

  // NOTE: Purana hardcoded 'Basic admin:password123' header hata diya.
  // Authorization header ab authInterceptor lagata hai (login ke baad JWT token).

  constructor(private http: HttpClient) { }

  getProducts(page: number = 0, size: number = 12, category?: string, search?: string): Observable<PageResponse<Product>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    if (category && category.trim() !== '') {
      params = params.set('category', category);
    }

    if (search && search.trim() !== '') {
      params = params.set('search', search);
    }

    return this.http.get<PageResponse<Product>>(this.baseUrl, { params: params });
  }

  saveBatchProducts(products: Product[]): Observable<Product[]> {
    return this.http.post<Product[]>(`${this.baseUrl}/batch`, products);
  }

  syncAmazonProducts(category: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/sync-amazon?category=${category}`, {}, {
      responseType: 'text' as 'json'
    });
  }

  reduceStock(productId: number, quantity: number): Observable<any> {
    return this.http.put(`${this.baseUrl}/reduce-stock?productId=${productId}&quantity=${quantity}`, {});
  }
}
