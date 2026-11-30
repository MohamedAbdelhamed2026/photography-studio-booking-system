# Photography Studio Booking System — Phase 1

Java/Maven/JPA (Hibernate) project with a PostgreSQL database for managing photography studio bookings, clients, employees, packages, and payments.

## Project Structure

* `src/` — Java source code, JPA entities, and `persistence.xml` configuration
* `sql/` — Database constraint and cascading foreign key scripts (`constraints_and_cascade.sql`)
* `pom.xml` — Maven dependencies and build configuration
* `.gitignore` — Excludes build output (`target/`) and local IDE files

## Local Setup

1. **Create the PostgreSQL database:** Create a database named `photography_studio_booking_system` in PostgreSQL and run the schema/seed setup used for Phase 1.
2. **Apply constraints & cascade rules:** Execute the SQL script inside `sql/constraints_and_cascade.sql` using `psql` or pgAdmin to enforce `CHECK` constraints (`package_price`, `payment_amount`) and `ON DELETE CASCADE` relationships.
3. **Configure `persistence.xml` carefully:**
   * Open `src/main/resources/META-INF/persistence.xml`.
   * Replace `//----YOUR_DB_PASSWORD----//` in `jakarta.persistence.jdbc.password` with your local PostgreSQL password (keep real passwords out of commits).
   * Check the `persistence-unit` name (`studio_photography`) so your code calls the exact matching name.
   * Check `hibernate.hbm2ddl.auto` (`update`) before running the app.
4. **Important — Running multiple times in a row:** Do not run the application twice back-to-back without reviewing `hibernate.hbm2ddl.auto` (`update`) and any seed/insert logic in code, as repeated runs can cause duplicate seeded records or unintended schema changes.
5. **Build and run:** Open the project in your IDE or run Maven build/run commands after setting up the database.

## Next Steps (Phase 2+)

* Implement advanced database objects and bonus tasks in dedicated branches or files without altering core Phase 1 constraints unless coordinated with the team.
