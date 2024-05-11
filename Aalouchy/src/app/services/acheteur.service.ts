import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AcheteurService {

  constructor(private http : HttpClient) { }

  getall(){
    return this.http.get(`${environment.url}/acheteur/getall`)
  }

  delete(id:any){
    return this.http.delete(`${environment.url}/acheteur/delete/${id}`)
  }
  add(Data: any): Observable<any> {
    return this.http.post(`${environment.url}/acheteur/save`, Data);
  }
  details(id: any): Observable<any> {
    return this.http.get(`${environment.url}/acheteur/getbyid/` + id);
  }
  update(id: any, data: any): Observable<any> {
    return this.http.put(`${environment.url}/acheteur/update/` + id, data);
  }
  signup(data: any): Observable<any> {
    return this.http.post(`${environment.url}/acheteur/signup`,data);
  }
  login(data: any): Observable<any> {
    return this.http.post<any>(`${environment.url}/acheteur/signin`, data);
  }
  logout(data: any): Observable<any> {
    return this.http.post<any>(`${environment.url}/acheteur/signout`, data);
  }
}
