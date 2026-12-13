import { Routes } from '@angular/router';
import { Login } from './features/auth/login/login';
import { List as AppointmentList } from './features/appointments/list/list';

export const routes: Routes = [
  { path: '', component: Login },
  { path: 'appointments', component: AppointmentList },
];
