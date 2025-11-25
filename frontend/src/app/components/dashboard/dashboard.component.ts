import { Component, OnInit } from '@angular/core';
import { ApodService } from '../../services/apod.service';

@Component({
  selector: 'app-dashboard',
  template: `
    <section class="card">
      <h2>Today</h2>
      <div *ngIf="apod; else loading">
        <h3>{{apod.title}}</h3>
        <div *ngIf="apod.media_type === 'image'">
          <img [src]="apod.url" [alt]="apod.title" (click)="open(apod)" style="max-width:100%; border-radius:8px; cursor:pointer"/>
        </div>
        <p>{{apod.explanation | slice:0:200}}...</p>
        <app-date-picker (picked)="onPicked($event)"></app-date-picker>
      </div>
      <ng-template #loading><p>Loading...</p></ng-template>
    </section>
  `
})
export class DashboardComponent implements OnInit {
  apod: any;
  constructor(private svc: ApodService) {}
  ngOnInit(): void { this.svc.today().subscribe(x => this.apod = x); }
  onPicked(v: any) { this.apod = v; }
  open(a: any) { /* placeholder for opening detail */ }
}
