export interface Client {
  id: string;
  firstName: string;
  lastName: string;
  email: string;
}

export interface CreateClientRequest {
  firstName: string;
  lastName: string;
  email: string;
}

export interface RentCarRequest {
  carId: string;
  clientId: string;
}
