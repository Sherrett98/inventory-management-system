# Inventory Management System

A stock control system built in Java for a reselling business, where products are bought at one price and resold for profit.

## Overview

Supports products, customers and orders with full create, view, edit and delete functionality, plus search and sorting to flag low stock and high-margin items. Built with a Java Swing GUI and a console interface as required by the brief.

## Design

- Object-oriented design with a clean separation between domain classes and manager (logic) classes
- An inheritance hierarchy for different product types (trainers, electrical items, collectibles)
- Defensive programming for validation and safe file handling
- JUnit tests across all core classes

## Running

Open in an IDE and run `MainConsole` for the console version or `MainGUI` for the graphical version.
