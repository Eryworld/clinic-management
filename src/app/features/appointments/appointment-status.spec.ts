import { describe, expect, it } from 'vitest';
import { isFinalAppointmentStatus, type AppointmentStatus } from './appointment-status';

describe('Estado final de una cita', () => {
  const cases: [AppointmentStatus, boolean][] = [
    ['Pendiente', false],
    ['Confirmada', false],
    ['Cancelada', true],
    ['Completada', true],
    ['No asistió', true],
  ];
  it.each(cases)('clasifica %s como final: %s', (status, expected) => {
    expect(isFinalAppointmentStatus(status)).toBe(expected);
  });
});
