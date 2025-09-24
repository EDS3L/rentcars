import { Component, OnInit } from '@angular/core';
import { ClientStore } from '../../../core/state/client.store';
import { ClientService } from '../../../core/services/client.service';
import { MatDialog } from '@angular/material/dialog';
import { RentCarDialogComponent } from '../../rentals/rent-car-dialog/rent-car-dialog.component';
import { Client } from '../../../core/models/client';
import { Observable } from 'rxjs';
import { SharedModule } from '../../../shared/shared.module';
import { ClientFormComponent } from '../client-form/client-form.component';

@Component({
  selector: 'app-client-list',
  standalone: true,
  imports: [SharedModule, ClientFormComponent],
  templateUrl: './client-list.component.html',
  styleUrls: ['./client-list.component.scss'],
})
export class ClientListComponent implements OnInit {
  clients$!: Observable<Client[]>;
  displayed = ['name', 'email', 'actions'];

  constructor(
    private store: ClientStore,
    private clientSvc: ClientService,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {
    this.clients$ = this.store.clients$;
    this.clientSvc.loadAll().subscribe();
  }

  openRentDialog(client: Client) {
    this.dialog.open(RentCarDialogComponent, { width: '480px', data: client });
  }
}
