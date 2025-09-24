import { Injectable } from '@angular/core';
import { ApiService } from './api.service';
import { Client, CreateClientRequest } from '../models/client';
import { tap } from 'rxjs/operators';
import { ClientStore } from '../state/client.store';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ClientService {
  constructor(private api: ApiService, private store: ClientStore) {}

  loadAll(): Observable<Client[]> {
    return this.api.get<Client[]>('/clients').pipe(tap((clients) => this.store.set(clients)));
  }

  create(req: CreateClientRequest): Observable<Client> {
    return this.api.post<Client>('/clients', req).pipe(tap((c) => this.store.add(c)));
  }
}
