import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { Client } from '../../../core/models/client';
import { Car } from '../../../core/models/car';
import { CarStore } from '../../../core/state/car.store';
import { CarService } from '../../../core/services/car.service';
import { RentalService } from '../../../core/services/rental.service';
import { map, Observable } from 'rxjs';
import { FormBuilder, Validators, FormGroup } from '@angular/forms';
import { SharedModule } from '../../../shared/shared.module';

@Component({
  selector: 'app-rent-car-dialog',
  standalone: true,
  imports: [SharedModule],
  templateUrl: './rent-car-dialog.component.html',
  styleUrls: ['./rent-car-dialog.component.scss'],
})
export class RentCarDialogComponent implements OnInit {
  cars$!: Observable<Car[]>;
  form: FormGroup;

  constructor(
    @Inject(MAT_DIALOG_DATA) public client: Client,
    private dialogRef: MatDialogRef<RentCarDialogComponent>,
    private store: CarStore,
    private carSvc: CarService,
    private rental: RentalService,
    private fb: FormBuilder
  ) {
    this.form = this.fb.group({ carId: ['', Validators.required] });
  }

  ngOnInit(): void {
    this.carSvc.loadAll().subscribe();
    this.cars$ = this.store.cars$.pipe(map((cars) => cars.filter((c) => c.status === 'AVAILABLE')));
  }

  rent() {
    if (this.form.invalid) return;
    this.rental
      .rent({ carId: this.form.value.carId, clientId: this.client.id })
      .subscribe((car) => this.dialogRef.close(car));
  }
}
