import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Subcategory } from '../model/subcategory';
import { Observable, map } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class SubcategoryServiceService {
  private subcategoryUrl: string;

  constructor(private http: HttpClient) { 
    this.subcategoryUrl = 'http://localhost:8085/subcategory';
  }
  
  public findAll(): Observable<Subcategory[]> {
    return this.http.get<any>(this.subcategoryUrl+"/getall").pipe(
      map(response => response.data) // Extract data array from response
    );
  }
  
  getall(){
    return this.http.get(`${environment.url}/subcategory/getall`)
  }
  public findById(id: number): Observable<Subcategory> {
    const url = `${this.subcategoryUrl}/${id}`;
    return this.http.get<Subcategory>(url);
  }

  public save(subcategory: Subcategory): Observable<Subcategory> {
    return this.http.post<Subcategory>(this.subcategoryUrl, subcategory);
  }

  public update(subcategory: Subcategory): Observable<Subcategory> {
    const url = `${this.subcategoryUrl}/${subcategory.id}`;
    return this.http.put<Subcategory>(url, subcategory);
  }

  public delete(id: number): Observable<void> {
    const url = `${this.subcategoryUrl}/${id}`;
    return this.http.delete<void>(url);
  }
}
