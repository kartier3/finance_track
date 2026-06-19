-- Create PostgreSQL database
CREATE DATABASE finance_tracker;

-- Connect to the database
\c finance_tracker;

-- The tables will be automatically created by Hibernate (spring.jpa.hibernate.ddl-auto=update)
-- based on the JPA entity definitions in the project
