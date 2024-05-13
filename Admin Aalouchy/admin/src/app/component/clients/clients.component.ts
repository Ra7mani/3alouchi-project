import { Component, OnInit } from '@angular/core';
import { Client } from 'src/app/models/client';
import { ClientServiceService } from 'src/app/services/client-service.service';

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
}
