import { Component, OnInit, ViewChild, ElementRef } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { TrainerService } from 'src/app/services/trainer.service';
import { RequirementService } from 'src/app/services/requirement.service';
import { Requirement } from 'src/app/models/requirement.model';
import { Trainer } from 'src/app/models/trainer.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-coordinator-view-requirements',
  templateUrl: './coordinator-view-requirements.component.html',
  styleUrls: ['./coordinator-view-requirements.component.css']
})
export class CoordinatorViewRequirementsComponent implements OnInit {
  @ViewChild('modal') modal: ElementRef;
  requirementForm: FormGroup;
  requirements: Requirement[] = [];
  trainers: Trainer[] = [];
  filteredTrainers: Trainer[] = [];
  selectedIndex: number;
  selectedTrainer: Trainer = null;

  constructor(private trainerService: TrainerService, private requirementService: RequirementService, private fb: FormBuilder, private router: Router) {
    this.requirementForm = this.fb.group({
      searchQuery: ['']
    });
  }

  ngOnInit(): void {
    this.getRequirements();
    this.getTrainers();
    this.setupFilter();
  }

  getRequirements() {
    this.requirementService.getAllRequirements().subscribe(data => {
      this.requirements = data;
    }, error => {
      console.error('Error fetching requirements', error);
    });
  }

  getTrainers() {
    this.trainerService.getAllTrainers().subscribe(data => {
      this.trainers = data;
      this.filteredTrainers = [...this.trainers];
    }, error => {
      console.error('Error fetching trainers', error);
    });
  }

  setupFilter() {
    this.requirementForm.get('searchQuery')?.valueChanges.subscribe(query => {
      this.filterTrainers(query);
    });
  }

  filterTrainers(searchQuery: string) {
    if (!searchQuery) {
      this.filteredTrainers = [];
      return;
    }

    searchQuery = searchQuery.toLowerCase();
    this.filteredTrainers = this.trainers.filter(trainer =>
      trainer.name.toLowerCase().includes(searchQuery) ||
      trainer.expertise.toLowerCase().includes(searchQuery));
  }

  assignTrainer(): void {
    if (this.selectedTrainer) {
      const requirement: Requirement = this.requirements[this.selectedIndex];
      console.log(this.selectedTrainer);
      requirement.trainer = this.selectedTrainer;
      requirement.status = "Closed";
      this.requirementService.updateRequirement(requirement.requirementId, requirement).subscribe((data) => {
        console.log(data);
        this.closeModal();
      });
    }
  }

  openModal(index: number): void {
    this.selectedIndex = index;
    this.filteredTrainers = [];
    this.requirementForm.get('searchQuery')?.setValue('');
    this.selectedTrainer = null;
    this.modal.nativeElement.classList.add('show');
  }

  closeModal(): void {
    this.modal.nativeElement.classList.remove('show');
  }

  selectTrainer(trainer: Trainer): void {
    this.selectedTrainer = trainer;
  }

  getTrainerName(trainerId: number): string {
    const trainer = this.trainers.find(t => t.trainerId === trainerId);
    return trainer ? trainer.name : 'Not Assigned';
  }

  removeTrainer(index: number): void {
    const requirement: Requirement = this.requirements[index];
    requirement.trainer = null;
    requirement.status = "Open";
    this.requirementService.updateRequirement(requirement.requirementId, requirement).subscribe((data) => {
      console.log(data);
    }, error => {
      console.error('Error updating requirement', error);
    });
  }
}