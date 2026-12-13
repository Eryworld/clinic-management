import { ComponentFixture, TestBed } from '@angular/core/testing';
import { List } from './list';

describe('List', () => {
  let component: List;
  let fixture: ComponentFixture<List>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [List] }).compileComponents();
    fixture = TestBed.createComponent(List);
    component = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('muestra los cinco estados y su clasificación', () => {
    const rows = Array.from((fixture.nativeElement as HTMLElement).querySelectorAll('li'))
      .map(row => row.textContent?.trim());
    expect(rows).toEqual([
      'Pendiente — Activa',
      'Confirmada — Activa',
      'Cancelada — Finalizada',
      'Completada — Finalizada',
      'No asistió — Finalizada',
    ]);
  });
});
