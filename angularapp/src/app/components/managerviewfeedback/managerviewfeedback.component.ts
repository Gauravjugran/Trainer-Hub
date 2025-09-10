import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Feedback } from 'src/app/models/feedback.model';
import { Trainer } from 'src/app/models/trainer.model';
import { AuthService } from 'src/app/services/auth.service';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
  selector: 'app-managerviewfeedback',
  templateUrl: './managerviewfeedback.component.html',
  styleUrls: ['./managerviewfeedback.component.css']
})
export class ManagerviewfeedbackComponent implements OnInit {
  feedbacks: Feedback[] = [];
  username: string = sessionStorage.getItem('username');
  userId: number;

  selectedTrainer: Trainer = null;
  isTrainerModalVisible = false;

  constructor(private feedbackService: FeedbackService, private authService: AuthService, private router: Router) { }

  ngOnInit(): void {
    this.getUserId(this.username);
  }

  deleteFeedback(id: number) {
    this.feedbackService.deleteFeedback(id).subscribe(
      () => { this.ngOnInit() }
    )
  }

  getUserId(username: string): void {
    this.authService.getUserId(username).subscribe(
      (id) => {
        this.userId = id;
        console.log('User ID:', this.userId);
        this.getAllFeedbacks(); // Call getAllFeedbacks after userId is set
      }
    );
  }

  getAllFeedbacks(): void {
    this.feedbackService.getAllFeedbacksByUserId(this.userId).subscribe(
      (data) => {
        this.feedbacks = data;
      }
    );
  }

  showTrainerInfo(trainer: any): void {
    this.selectedTrainer = trainer;
    this.isTrainerModalVisible = true;
  }

  closeTrainerModal(): void {
    this.isTrainerModalVisible = false;
  }
}
