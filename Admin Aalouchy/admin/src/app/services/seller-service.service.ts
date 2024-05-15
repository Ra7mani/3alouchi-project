import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs/internal/Observable';
import { map } from 'rxjs';
import { Seller } from '../models/seller';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class SellerServiceService {
  private SellerUrl: string;

  constructor(private http: HttpClient) { 
    this.SellerUrl = 'http://localhost:8085/vendeur';
  }
  
  public findAll(): Observable<Seller[]> {
    return this.http.get<any>(this.SellerUrl+"/getall").pipe(
      map(response => response.data) // Extract data array from response
    );
  }
  
  public findById(id: number): Observable<Seller> {
    const url = `${this.SellerUrl}/${id}`;
    return this.http.get<Seller>(url);
  }

  public save(product: Seller): Observable<Seller> {
    return this.http.post<Seller>(this.SellerUrl, product);
  }

  public update(product: Seller): Observable<Seller> {
    const url = `${this.SellerUrl}/${product.id}`;
    return this.http.put<Seller>(url, product);
  }

  public deletee(id: number): Observable<void> {
    const url = `${this.SellerUrl}/${id}`;
    return this.http.delete<void>(url);
  }
  delete(id:any){
    return this.http.delete(`${environment.url}/vendeur/delete/${id}`)
  }

}
