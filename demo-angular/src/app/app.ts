import {Component, inject, signal} from '@angular/core';
import {Book} from './graphql/book.graphql';
import {BooksService} from './service/book.service';
import {AsyncPipe, CommonModule, DatePipe} from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [
    CommonModule
  ],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('demo-angular');
  private svc = inject(BooksService);

  books$ = this.svc.getAll();

  selected = signal<Book | null>(null);
  loading = signal(false);
  error = signal<string | null>(null);

  select(id: string) {
    this.loading.set(true);
    this.error.set(null);
    this.svc.getById(id).subscribe({
      next: b => {
        this.selected.set(b);
        this.loading.set(false);
      },
      error: e => {
        this.error.set(String(e));
        this.loading.set(false);
      }
    });
  }

  asDate(s: string): Date {
    return new Date(s);
  }
}
