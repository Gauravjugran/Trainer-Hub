import { Component, OnInit } from '@angular/core';
import { Feedback } from 'src/app/models/feedback.model';
import { User } from 'src/app/models/user.model';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
  selector: 'app-coordinatorviewfeedback',
  templateUrl: './coordinatorviewfeedback.component.html',
  styleUrls: ['./coordinatorviewfeedback.component.css']
})
export class CoordinatorviewfeedbackComponent implements OnInit {
  feedbacks: Feedback[] = [];
  filteredFeedbacks: Feedback[] = [];
  selectedUser: User = null;
  selectedTrainer = { name: '', expertise: '', experience: '', certification: '' };
  isUserModalVisible = false;
  isTrainerModalVisible = false;

  constructor(private feedbackService: FeedbackService) { }

  ngOnInit(): void {
    this.getAllFeedbacks();
  }

  getAllFeedbacks(): void {
    this.feedbackService.getFeedbacks().subscribe(
      (data) => {
        this.feedbacks = data;
        this.filteredFeedbacks = [...this.feedbacks];
      }
    );
  }

  filterFeedbacks(event: Event): void {
    const selectedCategory = (event.target as HTMLSelectElement).value;
    const today = new Date();
    today.setHours(0, 0, 0, 0);

    if (selectedCategory === 'all') {
      this.filteredFeedbacks = [...this.feedbacks];
    } else if (selectedCategory === 'recent') {
      this.filteredFeedbacks = this.feedbacks
        .filter(feedback => {
          const feedbackDate = new Date(feedback.date);
          feedbackDate.setHours(0, 0, 0, 0);
          return feedbackDate.getTime() <= today.getTime();
        })
        .sort((a, b) => new Date(b.date).getTime() - new Date(a.date).getTime());
    } else if (selectedCategory === 'earlier') {
      this.filteredFeedbacks = this.feedbacks
        .filter(feedback => {
          const feedbackDate = new Date(feedback.date);
          feedbackDate.setHours(0, 0, 0, 0);
          return feedbackDate.getTime() <= today.getTime();
        })
        .sort((a, b) => new Date(a.date).getTime() - new Date(b.date).getTime());
    }
  }

  showProfile(feedback: any): void {
    this.selectedUser = feedback.user;
    this.isUserModalVisible = true;
  }

  closeUserModal(): void {
    this.isUserModalVisible = false;
  }

  viewTrainerInfo(feedback: any): void {
    this.selectedTrainer = feedback.trainer;
    this.isTrainerModalVisible = true;
  }

  closeTrainerModal(): void {
    this.isTrainerModalVisible = false;
  }
}
