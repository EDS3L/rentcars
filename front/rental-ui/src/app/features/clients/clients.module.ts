import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { ClientListComponent } from './client-list/client-list.component';
import { ClientFormComponent } from './client-form/client-form.component';
import { RouterModule } from '@angular/router';

@NgModule({
  imports: [
    SharedModule,
    ClientListComponent,
    ClientFormComponent,
    RouterModule.forChild([{ path: '', component: ClientListComponent }]),
  ],
})
export class ClientsModule {}
