import { Component } from '@angular/core';
import { FormBuilder, Validators, FormGroup } from '@angular/forms';
import { ClientService } from '../../../core/services/client.service';
import { SharedModule } from '../../../shared/shared.module';

@Component({
  selector: 'app-client-form',
  standalone: true,
  imports: [SharedModule],
  templateUrl: './client-form.component.html',
  styleUrls: ['./client-form.component.scss'],
})
export class ClientFormComponent {
  form: FormGroup;

  constructor(private fb: FormBuilder, private clientSvc: ClientService) {
    this.form = this.fb.group({
      firstName: ['', Validators.required],
      lastName: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
    });
  }

  add() {
    if (this.form.invalid) return;
    this.clientSvc.create(this.form.getRawValue() as any).subscribe(() => this.form.reset());
  }
}
