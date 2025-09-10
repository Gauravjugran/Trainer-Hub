import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { Login } from 'src/app/models/login.model';
import { User } from 'src/app/models/user.model';
import { AuthService } from 'src/app/services/auth.service';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css']
})
export class SignupComponent {
  signupForm: FormGroup;
  signupError: string;
  isLoading = false;
  passwordMismatch = false;

  constructor(private fb: FormBuilder, private router: Router, private service: AuthService) {
    this.signupForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      username: ['', Validators.required],
      mobileNumber: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', Validators.required],
      userRole: ['', Validators.required]
    });
  }

  signupUser() {
    if (this.signupForm.valid) {
      if (this.signupForm.value.password !== this.signupForm.value.confirmPassword) {
        this.passwordMismatch = true;
        return;
      } else {
        this.passwordMismatch = false;
        this.isLoading = true;
        const loginObj: Login = { username: this.signupForm.value.username, password: this.signupForm.value.password };
        const newUser: User = {
          email: this.signupForm.value.email,
          password: this.signupForm.value.password,
          username: this.signupForm.value.username,
          mobileNumber: this.signupForm.value.mobileNumber,
          userRole: this.signupForm.value.userRole
        };
        this.service.registerUser(newUser).subscribe(
          (user) => {
            this.service.loginUser(loginObj).subscribe(
              (result) => {
                console.log(result);
                sessionStorage.setItem('username', result.username);
                sessionStorage.setItem('token', result.token);
                sessionStorage.setItem('userRole', result.userRole);
                this.router.navigate(['/home']);
                setTimeout(() => {
                  this.isLoading = false;
                }, 2000);
              }
            );
          }
        );
      }
    }
  }
}
