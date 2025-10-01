import { gql } from 'apollo-angular';

// We'll treat DateTime as an ISO string from the server
export type DateTime = string;

export interface Author {
  id: string;
  firstName: string;
  lastName: string;
}

export interface Book {
  id: string;
  name: string;
  pageCount: number;
  publishedAt: DateTime; // custom scalar on server
  author: Author;
}

export interface AllBooksQuery {
  allBooks: Book[];
}

export const ALL_BOOKS_QUERY = gql`
  query AllBooks {
    allBooks {
      id
      name
      pageCount
      publishedAt
      author { id firstName lastName }
    }
  }
`;

export interface BookByIdVars { id: string; }
export interface BookByIdQuery { bookById: Book | null; }

export const BOOK_BY_ID_QUERY = gql`
  query BookById($id: ID!) {
    bookById(id: $id) {
      id
      name
      pageCount
      publishedAt
      author { id firstName lastName }
    }
  }
`;
