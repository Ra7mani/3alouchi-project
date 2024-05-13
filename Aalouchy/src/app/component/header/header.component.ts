import { Component, OnInit } from '@angular/core';
import { AcheteurService } from 'src/app/services/acheteur.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {
  user: any;
  constructor(private serviceclient: AcheteurService,
    
  ) { }

  ngOnInit(): void {
  }
  verif() {
    return localStorage.getItem('state') === '0';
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
          this.serviceclient.logout(this.user.refreshToken);
          console.log('Log out successful');
          localStorage.clear();
        } else if (result.isDismissed) {
          Swal.fire("Log out canceled", "", "info");
        }
      });
    }
  }
  
  
}
