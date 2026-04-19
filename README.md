# Restaurant Management System

## Project Description

A Java-based application for managing restaurant operations including customer records, menu items, order processing, and staff management. The system provides console and optional GUI interfaces with persistent MySQL database storage.

## Objectives

This project demonstrates the implementation of:
- Object-oriented programming principles (inheritance, polymorphism, encapsulation, abstraction)
- JDBC-based database connectivity and CRUD operations
- Layered application architecture (Presentation, Business Logic, Data Access)
- Modular and maintainable software design

## System Components

### Core Modules
- Customer Management – Register and manage customer information
- Menu Management – Maintain food and beverage catalog with pricing
- Order Management – Process orders, add items, calculate bills, track status
- Staff Management – Manage restaurant staff roles and details

### Database Layer
- MySQL database with normalized tables and relationships
- Schema and sample data available in `database/restaurant-db.sql`

### Application Layer
- Model classes representing business entities
- DAO classes for database operations using JDBC
- Console-based interface and optional Swing GUI

## Technologies Used

- Programming Language: Java (JDK 17 recommended)
- Database: MySQL
- UI: Console (CLI), Java Swing (if implemented)
- Database Driver: MySQL Connector/J
- Architecture: Layered (3-tier)

## Features

- CRUD operations across all modules
- Order processing with itemized billing
- Basic search functionality
- Input validation and exception handling
- Console interface and optional GUI support


## Project Structure

├── src/
│   ├── model/      # Entity classes
│   ├── dao/        # Data access layer
│   ├── ui/         # User interface
│   └── util/       # Utility classes (e.g., DB connection)
├── database/       # SQL schema


## OOP Concepts Demonstrated
- Abstraction using abstract classes (e.g., Person, MenuItem)
- Inheritance (e.g., Customer and Staff)
- Polymorphism through method overriding
- Encapsulation using private fields and getters/setters
- Use of collections such as ArrayList and HashMap

  
## Versions
v1.0 – Console-based application
v2.0 – GUI-based application (Swing)
