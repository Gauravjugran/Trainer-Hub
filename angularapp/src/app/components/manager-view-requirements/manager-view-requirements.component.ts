import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Requirement } from 'src/app/models/requirement.model';
import { RequirementService } from 'src/app/services/requirement.service';

@Component({
  selector: 'app-manager-view-requirements',
  templateUrl: './manager-view-requirements.component.html',
  styleUrls: ['./manager-view-requirements.component.css']
})
export class ManagerViewRequirementsComponent implements OnInit {
  requirements: Requirement[] = [];
  filteredRequirements: Requirement[] = [];
  requirementIdToDelete: number | null = null;
  searchTitle: string = '';
  filterStatus: string = 'all';
  searchText: string = '';

  constructor(private requirementService: RequirementService, private router: Router) { }

  ngOnInit(): void {
    this.getAllRequirements();
  }

  getAllRequirements() {
    this.requirementService.getAllRequirements().subscribe((result) => {
      this.requirements = result;
      this.applyFilters();
    });
  }

  applyFilters() {
    this.filteredRequirements = this.requirements.filter(req => {
      const matchesTitle = req.title.toLowerCase().includes(this.searchTitle.toLowerCase());
      const matchesStatus = this.filterStatus === 'all' || req.status.toLowerCase() === this.filterStatus.toLowerCase();
      return matchesTitle && matchesStatus;
    });
  }

  onSearchTitleChange() {
    this.applyFilters();
  }

  onFilterStatusChange() {
    this.applyFilters();
  }

  viewTrainer(id: number) {
    this.router.navigate(['/trainer-details', id]);
  }

  searchRequirements() {
    this.filteredRequirements = this.requirements.filter(requirement =>
      requirement.title.toLowerCase().includes(this.searchText.toLowerCase())
    );
  }

  confirmDelete(id: number) {
    this.requirementIdToDelete = id;
  }

  deleteRequirement() {
    if (this.requirementIdToDelete !== null) {
      this.requirementService.deleteRequirement(this.requirementIdToDelete).subscribe(() => {
        this.getAllRequirements();
        this.requirementIdToDelete = null;
      });
    }
  }

  closeModal() {
    this.requirementIdToDelete = null;
  }

  editRequirement(id: number) {
    this.router.navigate(['/edit-requirement', id]);
  }
}