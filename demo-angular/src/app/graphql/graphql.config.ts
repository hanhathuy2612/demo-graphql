import {inject} from '@angular/core';
import {HttpLink} from 'apollo-angular/http';
import type {ApolloClientOptions} from '@apollo/client/core';
import {InMemoryCache} from '@apollo/client/core';

/**
 * Angular 20: provider-style configuration for Apollo.
 * Points at Spring Boot's default /graphql endpoint.
 */
export function createApolloOptions(): ApolloClientOptions<any> {
  const httpLink = inject(HttpLink);
  return {
    link: httpLink.create({uri: '/graphql'}), // or 'http://localhost:8080/graphql'
    cache: new InMemoryCache(),
  };
}
