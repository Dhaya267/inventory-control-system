# Inventory Control System (Java)

A beginner-friendly console-based application to manage product inventory.

## Features
- View all products
- Add new products
- Update product stock quantities
- Search products by name
- Remove products
- Find low-stock products using a chosen threshold

## Technology
- Java 17
- Maven
- Java Collections (ArrayList)

## Requirements
- JDK 17 or later
- Maven (or an IDE such as Eclipse or IntelliJ)

## Run using Maven
Open a terminal in this project folder and run:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.codtech.inventory.InventoryControlApp"
```

You can also import this folder as a Maven project in Eclipse or IntelliJ and run
`InventoryControlApp.java`.

## Project note
This is an educational demo. Product data is stored in memory and resets when
the program exits. It does not use a database or connect to a real store.
