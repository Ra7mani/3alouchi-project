import { Component, OnInit } from '@angular/core';
import { Seller } from 'src/app/models/seller';
import { SellerServiceService } from 'src/app/services/seller-service.service';
import Swal from 'sweetalert2';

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
  supprimer(id:any){
    Swal.fire({
      title: "Are you sure?",
      text: "You won't be able to revert this!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#3085D6",
      cancelButtonColor: "#d33",
      confirmButtonText: "Yes, delete it!"
    }).then((result) => {
      if (result.isConfirmed) {
        this.sellersservice.delete(id).subscribe((res:any)=>{
          console.log("Room deleted" ,res)
          this.getUsers();
        })
        Swal.fire({ 
          title: "Deleted!",
          text: "Seller has been deleted.",
          icon: "success"
        });
      }
    });
    
  }
}
