import {Injectable} from '@angular/core';
import {Apollo} from 'apollo-angular';
import {map} from 'rxjs/operators';
import {ALL_BOOKS_QUERY, AllBooksQuery, Book, BOOK_BY_ID_QUERY, BookByIdQuery, BookByIdVars} from '../graphql/book.graphql';
import {Observable} from 'rxjs';

@Injectable({providedIn: 'root'})
export class BooksService {
  constructor(private apollo: Apollo) {
  }

  getAll(): Observable<Book[]> {
    return this.apollo.watchQuery<AllBooksQuery>({
      query: ALL_BOOKS_QUERY
    }).valueChanges.pipe(map(r => r.data.allBooks));
  }

  getById(id: string): Observable<Book | null> {
    return this.apollo.watchQuery<BookByIdQuery, BookByIdVars>({
      query: BOOK_BY_ID_QUERY, variables: {id}
    }).valueChanges.pipe(map(r => r.data.bookById as Book | null));
  }
}
