# Java JDBC MySQL Example

This project is a simple Java program that connects to a MySQL database using JDBC, creates a table, inserts sample data, and prints the results to the console.

## Features

- Connects to a MySQL database using JDBC
- Creates a table named `maths` if it does not exist
- Inserts sample student marks into the table
- Reads and displays all records from the table

## Technologies used

- Java
- JDBC (Java Database Connectivity)
- MySQL Database

## Project structure

- `src/pratice/newtable.java` – Main Java class handling database connection and operations

## How to run

1. Install MySQL and create a database named `bhuvi`.
2. Ensure the MySQL JDBC driver (Connector/J) is added to your project classpath.
3. Update the connection details (`url`, `username`, `password`) in `newtable.java` as required.
4. Compile and run the program:
