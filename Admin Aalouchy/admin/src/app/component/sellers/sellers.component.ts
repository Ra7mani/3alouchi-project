import { Component, OnInit } from '@angular/core';
import { Seller } from 'src/app/models/seller';
import { SellerServiceService } from 'src/app/services/seller-service.service';

@Component({
  selector: 'app-sellers',
  templateUrl: './sellers.component.html',
  styleUrls: ['./sellers.component.css']
})
export class SellersComponent implements OnInit {

  Sellers: Seller[] = []; 

  constructor(private sellersservice: SellerServiceService) { }

  ngOnInit(): void {
     this.getUsers();
  }

 getUsers(): void {
    this.sellersservice.findAll()
      .subscribe(seller=> this.Sellers = seller );
  }
}
