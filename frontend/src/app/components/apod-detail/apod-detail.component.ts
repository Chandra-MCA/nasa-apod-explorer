import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-apod-detail',
  template: `
    <div *ngIf="apod" class="modal">
      <div class="modal-content">
        <button (click)="close()">✕</button>
        <h3>{{apod.title}} ({{apod.date}})</h3>
        <img *ngIf="apod.media_type==='image'" [src]="apod.hdurl || apod.url" style="max-width:100%"/>
        <p>{{apod.explanation}}</p>
      </div>
    </div>
  `
})
export class ApodDetailComponent {
  @Input() apod: any;
  close() { this.apod = null; }
}
