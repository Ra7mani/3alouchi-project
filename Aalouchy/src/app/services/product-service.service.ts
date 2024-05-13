import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Product } from '../model/product';
import { Observable } from 'rxjs/internal/Observable';
import { map, tap } from 'rxjs';
import { environment } from 'src/environments/environment';


@Injectable({
  providedIn: 'root'
})
export class ProductServiceService {

  private productUrl: string;

  constructor(private http: HttpClient) { 
    this.productUrl = 'http://localhost:8085/product';
  }
  
  public findAll(): Observable<Product[]> {
    return this.http.get<any>(this.productUrl+"/getall").pipe(
      map(response => response.data) // Extract data array from response
    );
  }
  getall(){
    return this.http.get(`${environment.url}/product/getall`)
  }
  public findById(id: number): Observable<Product> {
    const url = `${this.productUrl}/${id}`;
    return this.http.get<Product>(url);
  }

  public save(product: Product): Observable<Product> {
    return this.http.post<Product>(this.productUrl, product);
  }

  public update(product: Product): Observable<Product> {
    const url = `${this.productUrl}/${product.id}`;
    return this.http.put<Product>(url, product);
  }

  public delete(id: number): Observable<void> {
    const url = `${this.productUrl}/${id}`;
    return this.http.delete<void>(url);
  }

}
