import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { NavigationStart, Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  submitted = false;
  loginError = '';
  isLoading: boolean = false;
  constructor(private formBuilder: FormBuilder, private router: Router, private service: AuthService) {
  }

  ngOnInit(): void {
    this.loginForm = this.formBuilder.group({
      username: ['', [Validators.required, Validators.pattern(/^[A-Za-z\s]+$/)]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  onSubmit(): void {
    if (this.loginForm.valid) {
      this.isLoading = true;
      this.service.loginUser(this.loginForm.value).subscribe(
        (result) => {
          console.log(result);
          sessionStorage.setItem('username', result.username)
          sessionStorage.setItem('token', result.token);
          sessionStorage.setItem('userRole', result.userRole);
          this.router.navigate(['/home'])
          setTimeout(() => {
            this.isLoading = false;
          }, 2000)
        }
      )
    }
  }
}
