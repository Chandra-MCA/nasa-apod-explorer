import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
  <div class="app">
    <header><h1>NASA APOD Explorer</h1></header>
    <main>
      <app-dashboard></app-dashboard>
      <app-gallery></app-gallery>
    </main>
    <footer>Spring Boot + Angular • Local</footer>
  </div>
  `,
  styles: [`
    .app { max-width:1100px; margin:20px auto; color:#eaf2ff; font-family: Arial, sans-serif; }
    header {text-align:center; margin-bottom:12px;}
  `]
})
export class AppComponent {}
