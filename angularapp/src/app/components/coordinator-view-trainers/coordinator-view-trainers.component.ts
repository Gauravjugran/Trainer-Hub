import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { SafeResourceUrl, DomSanitizer } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { Trainer } from 'src/app/models/trainer.model';
import { TrainerService } from 'src/app/services/trainer.service';

@Component({
  selector: 'app-coordinator-view-trainers',
  templateUrl: './coordinator-view-trainers.component.html',
  styleUrls: ['./coordinator-view-trainers.component.css']
})
export class CoordinatorViewTrainersComponent implements OnInit {

  trainerForm: FormGroup;
  trainers: Trainer[] = [];
  filteredTrainers: Trainer[] = [];
  trainerToDelete: Trainer | null = null;
  pdfUrl: SafeResourceUrl | null = null;
  showModal: boolean = false;

  constructor(
    private fb: FormBuilder,
    private trainerService: TrainerService,
    private router: Router,
    private sanitizer: DomSanitizer
  ) {
    this.trainerForm = this.fb.group({
      searchText: [''],
      filterStatus: ['']
    });
  }

  ngOnInit(): void {
    this.getAllTrainers();

    this.trainerForm.get('searchText').valueChanges.subscribe(() => {
      this.applyFilters();
    });

    this.trainerForm.get('filterStatus').valueChanges.subscribe(() => {
      this.applyFilters();
    });
  }

  getAllTrainers() {
    this.trainerService.getAllTrainers().subscribe((data) => {
      this.trainers = data;
      this.applyFilters();
    });
  }

  applyFilters() {
    const searchText = this.trainerForm.get('searchText').value.toLowerCase();
    const filterStatus = this.trainerForm.get('filterStatus').value;

    this.filteredTrainers = this.trainers.filter(trainer => {
      const matchesName = trainer.name.toLowerCase().includes(searchText);
      const matchesStatus = !filterStatus || trainer.status.toLowerCase() === filterStatus.toLowerCase();
      return matchesName && matchesStatus;
    });
  }

  toggleStatus(trainer: Trainer) {
    const newStatus = trainer.status === 'Active' ? 'InActive' : 'Active';
    trainer.status = newStatus;
    this.trainerService.updateTrainer(trainer.trainerId, trainer).subscribe(
      () => {
        this.applyFilters();
      },
      (error) => {
        console.error('Error updating trainer status:', error);
      }
    );
  }

  editTrainer(id: number) {
    this.router.navigate(['/edit-trainer', id]);
  }

  confirmDelete(trainer: Trainer) {
    this.trainerToDelete = trainer;
  }
  cancelDelete() {
    this.trainerToDelete = null;
  }

  deleteTrainer() {
    if (this.trainerToDelete) {
      this.trainerService.deleteTrainer(this.trainerToDelete.trainerId).subscribe(
        () => {
          this.trainerToDelete = null;
          this.getAllTrainers();
        }
      );
    }
  }

  viewResume(resume: string) {
    this.pdfUrl = this.sanitizer.bypassSecurityTrustResourceUrl(`data:application/pdf;base64,${resume}`);
    this.showModal = true;
  }

  closePopup() {
    this.showModal = false;
    this.pdfUrl = null;
  }
}
