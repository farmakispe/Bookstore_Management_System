# Bookstore Management System

Πλήρης εφαρμογή παράδειγμα με Spring Boot (JWT + MySQL) και React + Material UI.

## Backend
- **Stack**: Spring Boot 3, Spring Security (JWT), Spring Data JPA, MySQL, springdoc (Swagger).
- **Οντότητες**: `Book`, `Author`, `User`, `Order`, `OrderItem`.
- **Layers**: Repository, Service, Controller.
- **Auth**: JWT με ρόλους USER/ADMIN.
- **Docs**: Swagger UI στο `/swagger-ui.html`.

### Εκτέλεση
1. Δημιούργησε DB `bookstore` στη MySQL.
2. Άλλαξε `spring.datasource.username/password` στο `backend/src/main/resources/application.properties`.
3. Από τον φάκελο `backend`:
   ```bash
   ./mvnw spring-boot:run  # ή mvn spring-boot:run
   ```
4. Προαιρετικά, πρόσθεσε έναν admin χρήστη από SQL ή με προσωρινό endpoint.

## Frontend
- **Stack**: React + Vite, Material UI, React Router, Axios (JWT interceptor).
- **Σελίδες**: Home (αναζήτηση/λίστα βιβλίων), Cart, Checkout, Login, Register, Admin (CRUD βιβλίων).

### Εκτέλεση
```bash
cd frontend
npm install
npm run dev
```
Το API αναμένεται στο `http://localhost:8080/api`.

## Tests
- Ένα απλό smoke test για το Spring context (`SmokeTest`). Πρόσθεσε unit & integration tests όπως ζητείται.

## Σημειώσεις
- Το secret key του JWT βρίσκεται στο `JwtService` (αλλάξτε το!).
- Τα admin endpoints προστατεύονται με `@PreAuthorize("hasRole('ADMIN')")`.
- Τα public GET endpoints για βιβλία δεν απαιτούν auth.
