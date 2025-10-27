# Qualifier Demo (Spring Boot)

Demonstrates **custom qualifier annotations** in Spring:
- Marker qualifiers: `@Fast`, `@Stripe`
- Composed qualifier: `@StripeFast` (combines `@Stripe` + `@Fast`)
- Value-carrying qualifier: `@Tenant("acme")`, `@Tenant("globex")`
- Primary vs qualifier precedence

## Run

```bash
mvn spring-boot:run
```

## Endpoints

- `GET /api/who/fast` → bean selected with `@Fast`
- `GET /api/who/stripe-default` → primary `@Stripe` bean
- `GET /api/who/all` → all `PaymentService` beans
- `GET /api/who/stripe` → only beans with `@Stripe`
- `GET /api/pricing` → value-based qualifier injection using `@Tenant`

## Tests

```bash
mvn -q -DskipTests=false test
```
