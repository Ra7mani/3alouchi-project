import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {
  user: any;
  username: string | null = null;
  email: string | null = null;
  constructor(private serviceauth: AuthService,
    private router: Router) { }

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
  logOut() {
    const userString = localStorage.getItem('userconnect');
  
    if (userString) {
      this.user = JSON.parse(userString);
      
      Swal.fire({
        title: "Are you sure you want to log out now?",
        showDenyButton: true,
        showCancelButton: false,
        confirmButtonText: "Log out",
        denyButtonText: "Cancel"
      }).then((result) => {
        if (result.isConfirmed) {
          Swal.fire("Log out Successful!", "", "success");
          console.log('Log out successful');
          this.serviceauth.logout(this.user.refreshToken);
          console.log('Log out successful');
          localStorage.clear();
          this.router.navigate(['/signin']);
        } else if (result.isDismissed) {
          Swal.fire("Log out canceled", "", "info");
        }
      });
    }
  }
}
