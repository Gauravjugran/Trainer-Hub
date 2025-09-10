import { Component, OnInit } from '@angular/core';
import { Requirement } from 'src/app/models/requirement.model';
import { RequirementService } from 'src/app/services/requirement.service';

@Component({
  selector: 'app-selected-trainers',
  templateUrl: './selected-trainers.component.html',
  styleUrls: ['./selected-trainers.component.css']
})
export class SelectedTrainersComponent implements OnInit {
  requirements: Requirement[] = [];
  currentIndex = 0;
  currentRequirement: Requirement;

  constructor(private requirementService: RequirementService) { }

  ngOnInit(): void {
    this.getAllRequirements();
  }

  getAllRequirements() {
    this.requirementService.getAllRequirements().subscribe(
      (data) => {
        this.requirements = data.filter(r => r.status === 'Closed');
        console.log(this.requirements);
        if (this.requirements.length > 0) {
          this.updateDisplayedTrainer();
        }
      },
      (error) => {
        console.error('Error fetching requirements:', error);
      }
    );
  }

  updateDisplayedTrainer() {
    console.log('Displaying Trainer:', this.requirements[this.currentIndex]);
    this.currentRequirement = this.requirements[this.currentIndex];
  }

  goToPreviousTrainer() {
    if (this.currentIndex > 0) {
      this.currentIndex--;
      this.updateDisplayedTrainer();
    }
  }

  goToNextTrainer() {
    if (this.currentIndex < this.requirements.length - 1) {
      this.currentIndex++;
      this.updateDisplayedTrainer();
    }
  }
}
