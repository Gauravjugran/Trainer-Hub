import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Trainer } from '../models/trainer.model';
import { environment } from '../../environments/environment';


@Injectable({
  providedIn: 'root'
})
export class TrainerService {

  private apiUrl: string = environment.apiUrl;
  constructor(private http: HttpClient) { }
  getAllTrainers(): Observable<Trainer[]> {
    return this.http.get<Trainer[]>(this.apiUrl + '/trainer')
  }
  getTrainerById(trainerId: number): Observable<Trainer> {
    return this.http.get<Trainer>(this.apiUrl + '/trainer/' + trainerId)
  }
  addTrainer(trainer: Trainer): Observable<Trainer> {
    return this.http.post<Trainer>(this.apiUrl + '/trainer', trainer);
  }
  updateTrainer(trainerId: number, trainer: Trainer): Observable<Trainer> {
    return this.http.put<Trainer>(this.apiUrl + '/trainer/' + trainerId, trainer);
  }
  deleteTrainer(trainerId: number): Observable<void> {
    return this.http.delete<void>(this.apiUrl + '/trainer/' + trainerId);
  }
  updateTrainerStatus(trainerId: number, status: string): Observable<void> {
    return this.http.put<void>(this.apiUrl + '/trainer/' + trainerId, status);
  }
}