import { Component, OnInit } from '@angular/core';
import { ApodService } from '../../services/apod.service';

@Component({
  selector: 'app-gallery',
  template: `
    <section class="card" style="margin-top:16px;">
      <h2>Recent</h2>
      <div style="display:grid; grid-template-columns: repeat(auto-fill,minmax(160px,1fr)); gap:8px;">
        <figure *ngFor="let item of items" style="margin:0; cursor:pointer;">
          <img *ngIf="item.media_type==='image'" [src]="item.url" [alt]="item.title" style="width:100%; height:110px; object-fit:cover; border-radius:6px" />
          <figcaption style="font-size:12px">{{item.date}} — {{item.title}}</figcaption>
        </figure>
      </div>
    </section>
  `
})
export class GalleryComponent implements OnInit {
  items: any[] = [];
  constructor(private svc: ApodService) {}
  ngOnInit(): void {
    this.svc.recent(12).subscribe(x => this.items = Array.isArray(x) ? x.reverse() : []);
  }
}
