import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

const BASIC_URL=["http://localhost:8080"];

@Injectable({
  providedIn: 'root'
})
export class CustomerService {

  constructor(private http:HttpClient) { }

  postcustomer(customer:any):Observable<any>{
    return this.http.post(BASIC_URL+"/api/customer",customer);
  }

  getcustomer():Observable<any>{
    return this.http.get(BASIC_URL+"/api/customers");
  }

  getcustomerById(id:number):Observable<any>{
    return this.http.get(BASIC_URL+"/api/customer/"+id);
  }
  deletecustomer(id:number):Observable<any>{
    return this.http.delete(BASIC_URL+"/api/customer/"+id);
  }
  updatecustomer(id:number, customer:any):Observable<any>{
    return this.http.put(BASIC_URL+"/api/customer/"+id,customer);
  }

}
