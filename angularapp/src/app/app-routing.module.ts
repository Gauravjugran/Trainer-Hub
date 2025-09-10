import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { SignupComponent } from './components/signup/signup.component';
import { LoginComponent } from './components/login/login.component';
import { ManagernavComponent } from './components/managernav/managernav.component';
import { HomePageComponent } from './components/home-page/home-page.component';
import { TrainerDetailsComponent } from './components/trainer-details/trainer-details.component';
import { ManagerRequirementComponent } from './components/manager-requirement/manager-requirement.component';
import { ManagerViewRequirementsComponent } from './components/manager-view-requirements/manager-view-requirements.component';
import { SelectedTrainersComponent } from './components/selected-trainers/selected-trainers.component';
import { CoordinatorViewTrainersComponent } from './components/coordinator-view-trainers/coordinator-view-trainers.component';
import { ManagerviewfeedbackComponent } from './components/managerviewfeedback/managerviewfeedback.component';
import { TrainerManagementComponent } from './components/trainer-management/trainer-management.component';
import { AuthGuard } from './services/auth.guard';
import { CoordinatorViewRequirementsComponent } from './components/coordinator-view-requirements/coordinator-view-requirements.component';
import { CoordinatorviewfeedbackComponent } from './components/coordinatorviewfeedback/coordinatorviewfeedback.component';
import { ManagerpostfeedbackComponent } from './components/managerpostfeedback/managerpostfeedback.component';
import { ErrorComponent } from './components/error/error.component';


const routes: Routes = [

  { path: 'login', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'managernav', canActivate: [AuthGuard], component: ManagernavComponent },
  { path: 'trainer-details/:id', canActivate: [AuthGuard], component: TrainerDetailsComponent },
  { path: 'home', canActivate: [AuthGuard], component: HomePageComponent },
  { path: 'add-requirement', canActivate: [AuthGuard], component: ManagerRequirementComponent },
  { path: 'view-requirements', canActivate: [AuthGuard], component: ManagerViewRequirementsComponent },
  { path: '', redirectTo: 'signup', pathMatch: 'full' },
  { path: 'selected-trainer', canActivate: [AuthGuard], component: SelectedTrainersComponent },
  { path: 'manager-feedbacks', canActivate: [AuthGuard], component: ManagerviewfeedbackComponent },
  { path: 'edit-requirement/:id', canActivate: [AuthGuard], component: ManagerRequirementComponent },
  { path: 'view-trainer', canActivate: [AuthGuard], component: CoordinatorViewTrainersComponent },
  { path: 'add-trainer', canActivate: [AuthGuard], component: TrainerManagementComponent },
  { path: 'edit-trainer/:id', canActivate: [AuthGuard], component: TrainerManagementComponent },
  { path: 'coordinatorview-requirements', canActivate: [AuthGuard], component: CoordinatorViewRequirementsComponent },
  { path: 'coordinatorview-feedbacks', canActivate: [AuthGuard], component: CoordinatorviewfeedbackComponent },
  { path: 'add-feedback/:id', canActivate: [AuthGuard], component: ManagerpostfeedbackComponent },
  { path: 'error', component: ErrorComponent }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }