import { Component, OnInit } from '@angular/core';
import { AbstractControl, FormBuilder, FormGroup, ValidationErrors, ValidatorFn, Validators } from '@angular/forms';

@Component({
  selector: 'app-sign-up',
  templateUrl: './sign-up.component.html',
  styleUrls: ['./sign-up.component.css']
})
export class SignUpComponent{
  signUpForm!: FormGroup;
  passwordPattern = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA-Z]).{8,}$/;

  constructor(private fb: FormBuilder) {
    this.signUpForm = this.fb.group({
      firstName: ['', Validators.required],
      lastName: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      address: ['', Validators.required],
      specialty: ['', Validators.required],
      countryCode: ['', Validators.required],
      phoneNumber: ['', Validators.required],
      password: ['', [Validators.required, Validators.pattern(this.passwordPattern)]],
      confirmPassword: ['', Validators.required]
    });
  }

  get firstNameControls() {
    return this.signUpForm.get('firstName');
  }
  get emailControls() {
    return this.signUpForm.get('email');
  }
  get lastNameControls() {
    return this.signUpForm.get('lastName');
  }
  get addressControls() {
    return this.signUpForm.get('address');
  }
  
  get specialtyControls() {
    return this.signUpForm.get('specialty');
  }
  
  get phoneNumberControls() {
    return this.signUpForm.get('phoneNumber');
  }
  get passwordControls() {
    return this.signUpForm.get('password');
  }
  get confirmPasswordControls() {
    return this.signUpForm.get('confirmPassword');
  }
  
  onSubmit() {
    if (this.signUpForm.invalid) {
      this.validateAllFormFields(this.signUpForm);
      return;
    }

    // Further processing for form submission
  }

  validateAllFormFields(formGroup: FormGroup) {
    Object.keys(formGroup.controls).forEach(field => {
      const control = formGroup.get(field);

      if (control instanceof FormGroup) {
        this.validateAllFormFields(control);
      } else {
       this.signUpForm.markAllAsTouched();
      }
    });
  }
}
