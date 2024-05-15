import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs/internal/Observable';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class OrdersService {

  constructor(private http : HttpClient) { }

  getall() {
    return this.http.get(`${environment.url}/order/getall`)
  }

  delete(id:any){
    return this.http.delete(`${environment.url}/order/delete/${id}`)
  }
  add(Data: any): Observable<any> {
    return this.http.post(`${environment.url}/order/save`, Data);
  }
  details(id: any): Observable<any> {
    return this.http.get(`${environment.url}/order/getbyid/` + id);
  }
   

}
