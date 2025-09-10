import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Requirement } from 'src/app/models/requirement.model';
import { RequirementService } from 'src/app/services/requirement.service';

@Component({
  selector: 'app-manager-requirement',
  templateUrl: './manager-requirement.component.html',
  styleUrls: ['./manager-requirement.component.css']
})
export class ManagerRequirementComponent implements OnInit {
  requirementForm: FormGroup;
  successMessage: string | null = null;
  selectedRequirement: Requirement | null = null;
  requirementId: number | null = null;

  constructor(
    private fb: FormBuilder,
    private requirementService: RequirementService,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.requirementForm = this.fb.group({
      title: ['', Validators.required],
      description: ['', Validators.required],
      department: ['', Validators.required],
      duration: ['', [Validators.required, Validators.min(1)]],
      mode: ['', Validators.required],
      location: ['', [Validators.required, Validators.pattern(/^[A-Za-z\s]+$/)]],
      skillLevel: ['', Validators.required],
      budget: ['', [Validators.required, Validators.min(1)]],
      priority: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      this.requirementId = +params.get('id');
      if (this.requirementId) {
        this.requirementService.getRequirementById(this.requirementId).subscribe(
          (data: Requirement) => {
            this.selectedRequirement = data;
            this.requirementForm.patchValue(data);
          }
        );
      }

    });
  }

  addRequirement() {
    if (this.requirementForm.valid) {
      if (this.selectedRequirement == null) {
        this.requirementService.addRequirement(this.requirementForm.value).subscribe(() => {
          this.successMessage = 'Requirement Added Successfully!';
        });
      } else {
        this.requirementService.updateRequirement(this.requirementId!, this.requirementForm.value).subscribe(() => {
          this.successMessage = 'Requirement Updated Successfully!';
        });
      }
    }
  }

  closePopup() {
    this.successMessage = null;
    this.router.navigate(['/view-requirements']);
  }
}
