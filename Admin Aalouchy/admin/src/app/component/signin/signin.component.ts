import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-signin',
  templateUrl: './signin.component.html',
  styleUrls: ['./signin.component.css']
})
export class SigninComponent implements OnInit {

  registrationForm!: FormGroup;

  constructor(private serviceauth:AuthService, private fb: FormBuilder, private router:Router
  ) { }
  ngOnInit(): void {
    this.registrationForm = this.fb.group({
      username: ['', [Validators.required]],
      password: ['', [Validators.required]],
      
    }
    );
    localStorage.clear()

  }
  get nameControls() {
    return this.registrationForm.get('username');
    
  }
 
  
  get passwordControls() {
    return this.registrationForm.get('password');
    
  }

  login() {
    if (this.registrationForm.valid) {
      const formData = this.registrationForm.value;
      console.log("date", formData);
  
      this.serviceauth.login(formData).subscribe(
        response => {
          Swal.fire({
            title: "Login Successfully !",
            text: "Your are now connected.",
            icon: "success"
          });
          console.log('Login successful:', response);
          localStorage.setItem('userconnect', JSON.stringify(response));
          localStorage.setItem('token', response.accessToken);
          localStorage.setItem('refreshtoken', response.refreshToken);
          localStorage.setItem('state', '0'); 
          
        
          this.registrationForm.reset();
          this.router.navigate(['/home']);
        },
        error => {
          console.error('Login failed:', error);
        }
      );
    } else {
      this.registrationForm.markAllAsTouched();
    }
  }

}
