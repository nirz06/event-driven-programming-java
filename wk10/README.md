# Week 10 University Management System

JavaFX and MySQL capstone project.

## Setup

1. Run `database/schema.sql` in MySQL.
2. Update `DatabaseUtil.java` with the MySQL credentials for your system.
3. Run:
   ```bash
   mvn javafx:run
   ```

The application loads and refreshes student records on background tasks and prints a
heartbeat to the console every five seconds.
