import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AcheteurService } from 'src/app/services/acheteur.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css']
})
export class SignupComponent implements OnInit  {

  registrationForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private clientservice:AcheteurService,
    private router:Router
     
     ) {}


passwordvalidators(group: FormGroup): any {
  const password = group.get('password')?.value;
  const confirmPassword = group.get('passwordconfirm')?.value;
  return password === confirmPassword ? null : { mismatch: true };
}



get nameControls() {
  return this.registrationForm.get('username');
  
}
get emailControls() {
  return this.registrationForm.get('email');
  
}

get passwordControls() {
  return this.registrationForm.get('password');
  
}
get addressControls() {
  return this.registrationForm.get('adress');
  
}
get ageControls() {
  return this.registrationForm.get('age');
  
}
get passwordconfirmControls() {
  return this.registrationForm.get('passwordconfirm');
  
}

  ngOnInit(): void {
    this.registrationForm = this.fb.group({
      username: ['', [Validators.required]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required]],
      adress: ['', [Validators.required]],
      age: ['', [Validators.required]],
      image: ['', [Validators.required]],
      passwordconfirm: ['', [Validators.required]],
    },
    {
      validator: this.passwordvalidators 
    }
    );
  }

  
  




signup():void {
  if (this.registrationForm.valid) {
    const formData = this.registrationForm.value;
    console.log("date",formData);
  this.clientservice.signup(formData).subscribe(
    (response) => {
      console.log('Acheteur added successfully:', response);
      Swal.fire({
        title: "Register Successfully !",
        text: "Check you mail now to verify",
        icon: "success"
      });
      
      this.router.navigateByUrl("/home/signin");
    },
    (error) => {
      console.error('Error adding acheteur:', error);
    }
  );
}else {
  this.registrationForm.markAllAsTouched();
}
}
  

}
