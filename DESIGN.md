# Healthcare microservices design

## Services and data ownership

| Service | Port | Database | Owned data |
| --- | ---: | --- | --- |
| `medical-discovery-server` | 8761 | — | Eureka service registry |
| `patient-service` | 8081 | `patient_db` | Patient records and medical history |
| `doctor-service` | 8082 | `doctor_db` | Doctor profiles and availability |
| `appointment-service` | 8083 | `appointment_db` | Appointment records |

Each service owns its database and schema. Services do not share repositories, entity classes, or database connections.

## Appointment references

`Appointment` stores `patientId` and `doctorId` as scalar IDs. It deliberately has no JPA `@ManyToOne` relationship or cross-database foreign key: patient and doctor are owned by separate services and databases. Before saving a new appointment, Appointment Service resolves `patient-service` and `doctor-service` through Eureka using a load-balanced `RestTemplate`, then calls their ID endpoints. This keeps storage decoupled while checking that both records exist at creation time. A record may later be removed from its owning service, so this check is not a cross-service transaction.

## Local setup

Create PostgreSQL databases using `create-databases.sql`, then run services in this order: discovery server, patient service, doctor service, appointment service. Configure database credentials with environment variables `PATIENT_DB_PASSWORD`, `DOCTOR_DB_PASSWORD`, and `APPOINTMENT_DB_PASSWORD` (each defaults to `123456` for the supplied local exercise setup).
