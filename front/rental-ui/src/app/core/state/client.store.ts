import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { Client } from '../models/client';

@Injectable({ providedIn: 'root' })
export class ClientStore {
  private readonly _clients$ = new BehaviorSubject<Client[]>([]);
  readonly clients$ = this._clients$.asObservable();

  set(clients: Client[]) {
    this._clients$.next(clients);
  }
  add(client: Client) {
    this._clients$.next([client, ...this._clients$.value]);
  }
}
