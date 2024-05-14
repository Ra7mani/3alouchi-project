import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.css']
})
export class SidebarComponent implements OnInit {
  username: string | null = null;
  email: string | null = null;

  constructor() { }

  ngOnInit(): void {
var userConnectString = localStorage.getItem('userconnect');

if (userConnectString) {
    var userConnect = JSON.parse(userConnectString);

     this.email = userConnect.email;
     this.username = userConnect.username;

    console.log("Email:", this.email);
    console.log("Nom d'utilisateur:", this.username);
} else {
    console.log("L'objet userConnect n'existe pas dans le stockage local.");
}

  }
}
