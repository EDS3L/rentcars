import { Injectable } from '@angular/core';
import { ApiService } from './api.service';
import { Car, CreateCarRequest } from '../models/car';
import { tap } from 'rxjs/operators';
import { CarStore } from '../state/car.store';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class CarService {
  constructor(private api: ApiService, private store: CarStore) {}

  loadAll(): Observable<Car[]> {
    return this.api.get<Car[]>('/cars').pipe(tap((cars) => this.store.set(cars)));
  }

  create(req: CreateCarRequest): Observable<Car> {
    return this.api.post<Car>('/cars', req).pipe(tap((car) => this.store.add(car)));
  }
}
