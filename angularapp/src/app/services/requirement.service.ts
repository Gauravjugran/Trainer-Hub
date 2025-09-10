import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Requirement } from '../models/requirement.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class RequirementService {

  private apiUrl: string = environment.apiUrl;

  constructor(private http: HttpClient) { }
  addRequirement(requirement: Requirement): Observable<Requirement> {
    return this.http.post<Requirement>(this.apiUrl + '/requirement', requirement);
  }
  getAllRequirements(): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(this.apiUrl + '/requirement');
  }
  getRequirementById(requirementId: number): Observable<Requirement> {
    return this.http.get<Requirement>(this.apiUrl + "/requirement/" + requirementId);
  }
  updateRequirement(requirementId: number, requirement: Requirement): Observable<Requirement> {
    return this.http.put<Requirement>(this.apiUrl + "/requirement/" + requirementId, requirement);
  }
  getRequirementByTrainerId(trainerId: number): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(this.apiUrl + "/requirement/trainer/" + trainerId);
  }
  deleteRequirement(requirementId: number): Observable<void> {
    return this.http.delete<void>(this.apiUrl + "/requirement/" + requirementId);
  }
}
