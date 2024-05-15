import { Component, OnInit } from '@angular/core';
import { Client } from 'src/app/models/client';
import { ClientServiceService } from 'src/app/services/client-service.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-clients',
  templateUrl: './clients.component.html',
  styleUrls: ['./clients.component.css']
})
export class ClientsComponent implements OnInit {

  Clients: Client[] = []; 

  constructor(private clientsservice: ClientServiceService) { }

  ngOnInit(): void {
     this.getUsers();
  }

 getUsers(): void {
    this.clientsservice.findAll()
      .subscribe(client=> this.Clients = client );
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
        this.clientsservice.delete(id).subscribe((res:any)=>{
          console.log("client deleted" ,res)
          this.getUsers();
        })
        Swal.fire({ 
          title: "Deleted!",
          text: "Client has been deleted.",
          icon: "success"
        });
      }
    });
    
  }
}
