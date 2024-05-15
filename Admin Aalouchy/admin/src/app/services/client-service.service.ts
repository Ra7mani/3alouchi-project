import { Injectable } from '@angular/core';
import { Observable } from 'rxjs/internal/Observable';
import { map } from 'rxjs';
import { Client } from '../models/client';
import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment';
@Injectable({
  providedIn: 'root'
})
export class ClientServiceService {
  private SellerUrl: string;

  constructor(private http: HttpClient) { 
    this.SellerUrl = 'http://localhost:8085/acheteur';
  }
  
  public findAll(): Observable<Client[]> {
    return this.http.get<any>(this.SellerUrl+"/getall").pipe(
      map(response => response.data) // Extract data array from response
    );
  }
  
  public findById(id: number): Observable<Client> {
    const url = `${this.SellerUrl}/${id}`;
    return this.http.get<Client>(url);
  }

  public save(product: Client): Observable<Client> {
    return this.http.post<Client>(this.SellerUrl, product);
  }

  public update(product: Client): Observable<Client> {
    const url = `${this.SellerUrl}/${product.id}`;
    return this.http.put<Client>(url, product);
  }

  public deletee(id: number): Observable<void> {
    const url = `${this.SellerUrl}/${id}`;
    return this.http.delete<void>(url);
  }
  delete(id:any){
    return this.http.delete(`${environment.url}/acheteur/delete/${id}`)
  }
}
