export type AvailabilityStatus = 'AVAILABLE' | 'RENTED';

export interface Car {
  id: string;
  make: string;
  model: string;
  pricePerDay: number;
  status: AvailabilityStatus;
}

export interface CreateCarRequest {
  make: string;
  model: string;
  pricePerDay: number;
}
