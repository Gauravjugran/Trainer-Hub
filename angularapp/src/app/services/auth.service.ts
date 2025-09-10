import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { User } from '../models/user.model';
import { Observable } from 'rxjs';
import { Login } from '../models/login.model';
import { Router } from '@angular/router';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl: string = environment.apiUrl;

  constructor(private http: HttpClient, private router: Router) { }

  registerUser(user: User): Observable<any> {
    return this.http.post<User>(this.apiUrl + '/register', user);
  }

  loginUser(login: Login): Observable<any> {
    return this.http.post<any>(this.apiUrl + '/login', login);
  }
  getUserId(username: string): Observable<number> {
    return this.http.get<number>(this.apiUrl + '/userId/' + username);
  }

  isManager(): boolean {
    return sessionStorage.getItem('userRole') === environment.userRoles.manager;
  }

  isCoordinator(): boolean {
    return sessionStorage.getItem('userRole') === environment.userRoles.coordinator;
  }

  isLoggedIn(): boolean {
    return sessionStorage.getItem('token') !== null;
  }

  logout() {
    sessionStorage.clear();
    this.router.navigate(['/login']);
  }
}
