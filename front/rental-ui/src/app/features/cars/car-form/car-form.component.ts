import { Component } from '@angular/core';
import { FormBuilder, Validators, FormGroup } from '@angular/forms';
import { CarService } from '../../../core/services/car.service';
import { SharedModule } from '../../../shared/shared.module';

@Component({
  selector: 'app-car-form',
  standalone: true,
  imports: [SharedModule],
  templateUrl: './car-form.component.html',
  styleUrls: ['./car-form.component.scss'],
})
export class CarFormComponent {
  form: FormGroup;

  constructor(private fb: FormBuilder, private carSvc: CarService) {
    this.form = this.fb.group({
      make: ['', Validators.required],
      model: ['', Validators.required],
      pricePerDay: [null, [Validators.required, Validators.min(0.01)]],
    });
  }

  add() {
    if (this.form.invalid) return;
    this.carSvc.create(this.form.getRawValue() as any).subscribe(() => this.form.reset());
  }
}
