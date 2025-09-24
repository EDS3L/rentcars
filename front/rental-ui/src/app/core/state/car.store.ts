import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { Car } from '../models/car';

@Injectable({ providedIn: 'root' })
export class CarStore {
  private readonly _cars$ = new BehaviorSubject<Car[]>([]);
  readonly cars$ = this._cars$.asObservable();

  set(cars: Car[]) {
    this._cars$.next(cars);
  }
  add(car: Car) {
    this._cars$.next([car, ...this._cars$.value]);
  }
  update(updated: Car) {
    this._cars$.next(this._cars$.value.map((c) => (c.id === updated.id ? updated : c)));
  }
}
