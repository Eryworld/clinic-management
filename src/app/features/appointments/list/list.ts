import { Component } from '@angular/core';
import { APPOINTMENT_STATUSES, isFinalAppointmentStatus } from '../appointment-status';

@Component({
  selector: 'app-list',
  imports: [],
  templateUrl: './list.html',
  styleUrl: './list.scss',
})
export class List {
  readonly statuses = APPOINTMENT_STATUSES;
  readonly isFinal = isFinalAppointmentStatus;
}
