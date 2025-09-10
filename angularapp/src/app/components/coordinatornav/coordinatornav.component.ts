import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/services/auth.service';

@Component({
  selector: 'app-coordinatornav',
  templateUrl: './coordinatornav.component.html',
  styleUrls: ['./coordinatornav.component.css']
})
export class CoordinatornavComponent implements OnInit {
  logoutClicked: boolean = false;

  constructor(public service: AuthService) { }
  userRole: string;
  username: string;
  ngOnInit(): void {
    this.userRole = sessionStorage.getItem('userRole')
    this.username = sessionStorage.getItem('username')
  }
  confirmLogout() {
    this.service.logout();
  }
  cancelDelete() {
    this.logoutClicked = false;
  }
  doLogout() {
    this.logoutClicked = true;
  }

}
