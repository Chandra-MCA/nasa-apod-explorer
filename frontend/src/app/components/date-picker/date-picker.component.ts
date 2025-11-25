import { Component, EventEmitter, Output } from '@angular/core';
import { ApodService } from '../../services/apod.service';

@Component({
  selector: 'app-date-picker',
  template: `
    <div style="display:flex; gap:8px; margin-top:10px;">
      <input type="date" [(ngModel)]="date" max="{{maxDate}}" />
      <button (click)="fetch()">Fetch</button>
    </div>
  `
})
export class DatePickerComponent {
  @Output() picked = new EventEmitter<any>();
  date = '';
  maxDate = new Date().toISOString().slice(0,10);
  constructor(private svc: ApodService) {}
  fetch() {
    if (!this.date) return;
    this.svc.byDate(this.date).subscribe(x => this.picked.emit(x), e => alert('Error fetching'));
  }
}
