import { Component, OnInit } from '@angular/core';
import { DomSanitizer, SafeResourceUrl } from '@angular/platform-browser';
import { ActivatedRoute, Router } from '@angular/router';
import { Requirement } from 'src/app/models/requirement.model';
import { RequirementService } from 'src/app/services/requirement.service';

@Component({
  selector: 'app-trainer-details',
  templateUrl: './trainer-details.component.html',
  styleUrls: ['./trainer-details.component.css']
})
export class TrainerDetailsComponent implements OnInit {
  requirement: Requirement;
  requirementId: number;
  pdfUrl: SafeResourceUrl | null = null;
  showModal: boolean = false;
  ngOnInit(): void {
    this.requirementId = +this.route.snapshot.paramMap.get('id')
    this.getRequirementById()
  }

  constructor(private requirementService: RequirementService, private route: ActivatedRoute, private router: Router, private sanitizer: DomSanitizer) { }
  getRequirementById() {
    this.requirementService.getRequirementById(this.requirementId).subscribe(
      (data) => { this.requirement = data; }
    )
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


