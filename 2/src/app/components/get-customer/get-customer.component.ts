import { Component } from '@angular/core';
import { CustomerService } from 'src/app/service/customer.service';

@Component({
  selector: 'app-get-customer',
  templateUrl: './get-customer.component.html',
  styleUrls: ['./get-customer.component.css']
})
export class GetCustomerComponent {

  customers:any[]=[];

  constructor(private customerService: CustomerService) { }

  ngOnInit() {
    this.getcustomer();
  }

  getcustomer() {
    this.customerService.getcustomer().subscribe((res) => {
      console.log(res);
      this.customers = res;
    })
  }

  deletecustomer(id:number){
    this.customerService.deletecustomer(id).subscribe((res)=>{
      console.log(res);
      this.getcustomer();
    })
  }
}
