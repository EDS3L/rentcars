import { Injectable } from '@angular/core';
import { ApiService } from './api.service';
import { Car } from '../models/car';
import { RentCarRequest } from '../models/client';
import { tap } from 'rxjs/operators';
import { CarStore } from '../state/car.store';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class RentalService {
  constructor(private api: ApiService, private carStore: CarStore) {}

  rent(req: RentCarRequest): Observable<Car> {
    return this.api.post<Car>('/rentals', req).pipe(tap((car) => this.carStore.update(car)));
  }

  return(carId: string): Observable<Car> {
    return this.api
      .post<Car>(`/rentals/return/${carId}`, {})
      .pipe(tap((car) => this.carStore.update(car)));
  }
}
