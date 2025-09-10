import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Feedback } from '../models/feedback.model';
import { environment } from '../../environments/environment';
import { User } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class FeedbackService {

  private apiUrl: string = environment.apiUrl;

  constructor(private http: HttpClient) { }

  sendFeedback(feedback: Feedback): Observable<Feedback> {
    return this.http.post<Feedback>(this.apiUrl + '/feedback', feedback);
  }

  getAllFeedbacksByUserId(userId: number): Observable<Feedback[]> {
    return this.http.get<Feedback[]>(this.apiUrl + '/feedback/user/' + userId);
  }

  deleteFeedback(feedbackId: number): Observable<void> {
    return this.http.delete<void>(this.apiUrl + '/feedback/' + feedbackId);
  }

  getFeedbacks(): Observable<Feedback[]> {
    return this.http.get<Feedback[]>(this.apiUrl + '/feedback');
  }
  getUserById(userId: number): Observable<User> {
    return this.http.get<User>(this.apiUrl + '/user/' + userId);
  }
}
