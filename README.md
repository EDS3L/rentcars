Lekka aplikacja wypożyczalni aut w architekturze **Heksagonalnej (Ports & Adapters)**.  
Backend: **Spring Boot 3 / Java 21 / JPA (H2)**.  
Frontend: **Angular + Angular Material + RxJS**.

## Funkcje

- Zarządzanie flotą aut (lista, dodawanie, status AVAILABLE/RENTED)
- Zarządzanie klientami (lista, dodawanie)
- Wypożyczenie i zwrot auta (blokada ponownego wypożyczenia)
- Globalna obsługa błędów (409 → „This car is already rented”)

## Architektura

- **domain** – czysta logika (Car, Client, inwarianty, wyjątki, porty)
- **application** – use-case’y (FleetManagementService, ClientManagementService, RentalService)
- **infrastructure** – adaptery JPA, mapery, config (H2, CORS, DataSeeder)
- **presentation** – REST API (kontrolery, DTO, mappery, ControllerAdvice)
- **frontend** – Angular (core/features/shared), HTTP serwisy, dialog rent, snackbar errors
