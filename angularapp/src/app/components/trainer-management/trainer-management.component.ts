import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Trainer } from 'src/app/models/trainer.model';
import { TrainerService } from 'src/app/services/trainer.service';

@Component({
  selector: 'app-trainer-management',
  templateUrl: './trainer-management.component.html',
  styleUrls: ['./trainer-management.component.css'],
})
export class TrainerManagementComponent implements OnInit {

  trainerForm: FormGroup;
  selectedTrainer: Trainer = null;
  trainerId: number;
  showModal: boolean = false;
  successMessage: string | null = null;
  selectedFile: File | null = null;

  constructor(
    private fb: FormBuilder,
    private trainerService: TrainerService,
    private router: Router,
    private route: ActivatedRoute
  ) { }

  ngOnInit(): void {
    this.trainerForm = this.fb.group({
      name: ['', [Validators.required, Validators.pattern(/^[A-Za-z\s]+$/)]],
      email: ['', [Validators.required, Validators.email]],
      phone: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
      expertise: ['', Validators.required],
      experience: ['', [Validators.required, Validators.min(0)]],
      certification: ['', Validators.required],
      resume: [null, Validators.required]
    });

    this.route.paramMap.subscribe(params => {
      this.trainerId = +params.get('id');
      if (this.trainerId) {
        this.trainerService.getTrainerById(this.trainerId).subscribe(
          (data) => {
            this.selectedTrainer = data;
            this.trainerForm.patchValue(data);
          }
        );
      }
    });
  }

  onFileChange(event: any): void {
    this.selectedFile = event.target.files[0];
  }

  addOrUpdate(): void {
    if (this.trainerForm.valid) {
      if (this.selectedTrainer == null) {
        const reader = new FileReader();
        reader.onloadend = () => {
          const base64String = reader.result as string;
          const newTrainer: Trainer = {
            ...this.trainerForm.value,
            'resume': base64String.split(',')[1]
          };
          this.trainerService.addTrainer(newTrainer).subscribe({
            next: () => {
              this.successMessage = "Trainer Added Successfully!";
              this.showModal = true;
            }
          });
        }
        reader.readAsDataURL(this.selectedFile);
      }
      else {
        this.trainerService.updateTrainer(this.trainerId, this.trainerForm.value).subscribe(
          (data) => {
            this.successMessage = "Trainer Updated Successfully!";
            this.showModal = true;
          }
        );
      }
    }
  }

  closePopup() {
    this.successMessage = null;
    this.router.navigate(['/view-trainer']);
  }
}