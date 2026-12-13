export type AppointmentStatus = 'Pendiente' | 'Confirmada' | 'Cancelada' | 'Completada' | 'No asistió';

export const APPOINTMENT_STATUSES: readonly AppointmentStatus[] = [
  'Pendiente', 'Confirmada', 'Cancelada', 'Completada', 'No asistió',
];

const FINAL_STATUSES: ReadonlySet<AppointmentStatus> = new Set([
  'Cancelada', 'Completada', 'No asistió',
]);

export function isFinalAppointmentStatus(status: AppointmentStatus): boolean {
  return FINAL_STATUSES.has(status);
}
