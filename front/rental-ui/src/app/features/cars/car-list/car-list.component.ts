import { Component, OnInit } from '@angular/core';
import { SharedModule } from '../../../shared/shared.module';
import { CarFormComponent } from '../car-form/car-form.component';
import { CarStore } from '../../../core/state/car.store';
import { CarService } from '../../../core/services/car.service';
import { RentalService } from '../../../core/services/rental.service';
import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Car } from '../../../core/models/car';

@Component({
  selector: 'app-car-list',
  standalone: true,
  imports: [SharedModule, CarFormComponent],
  templateUrl: './car-list.component.html',
  styleUrls: ['./car-list.component.scss'],
})
export class CarListComponent implements OnInit {
  cars$!: Observable<Car[]>;
  displayed = ['make', 'model', 'pricePerDay', 'status', 'actions'];

  constructor(private store: CarStore, private carSvc: CarService, private rental: RentalService) {}

  ngOnInit(): void {
    this.cars$ = this.store.cars$;

    this.carSvc
      .loadAll()
      .pipe(
        catchError((err) => {
          console.error('[CarService] loadAll error', err);
          const fallback: Car[] = [
            {
              id: '1',
              make: 'Toyota',
              model: 'Corolla',
              pricePerDay: 50,
              status: 'AVAILABLE',
            } as Car,
          ];
          this.store.set(fallback);
          return of(fallback);
        })
      )
      .subscribe((cars) => console.log('[CarService] loaded', cars));

    this.store.cars$.subscribe((s) => console.log('[CarStore] cars$', s));
  }

  returnCar(car: Car) {
    this.rental.return(car.id).subscribe();
  }
}
