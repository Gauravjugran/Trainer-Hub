import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
  selector: 'app-managerpostfeedback',
  templateUrl: './managerpostfeedback.component.html',
  styleUrls: ['./managerpostfeedback.component.css']
})
export class ManagerpostfeedbackComponent implements OnInit {
  username: string = sessionStorage.getItem('username');
  userId: number;
  trainerId: number;
  feedbackForm: FormGroup;
  showModal: boolean = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private feedbackService: FeedbackService,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.feedbackForm = this.fb.group({
      feedbackText: ['', Validators.required],
      category: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.getUserId(this.username);
    this.trainerId = +this.route.snapshot.paramMap.get('id');
  }

  getUserId(username: string): void {
    this.authService.getUserId(username).subscribe(
      (id) => {
        this.userId = id;
        console.log('User ID:', this.userId);
      },

    );
  }

  addFeedback() {
    if (this.feedbackForm.valid) {
      const newFeedback = {
        user: { userId: this.userId },
        trainer: { trainerId: this.trainerId },
        ...this.feedbackForm.value
      };
      this.feedbackService.sendFeedback(newFeedback).subscribe(
        (data) => {
          this.feedbackForm.reset();
          console.log(data);
          this.showModal = true;
        }

      );
    }
  }

  closeModal() {
    this.showModal = false;
    this.router.navigate(['/manager-feedbacks'])
  }
}
