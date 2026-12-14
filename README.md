# Computer Repair Shop App

## Overview
A terminal-based Java application for generating customer quotations at a computer repair shop. The program calculates quotation charges based on the customer's request and adds on express service fees or deducts a student discount as appropriate. It can also generate a summary of quotations created during a session.

This program was written for an Assignment during my Higher Diplomacy in Cybersecurity and was submitted November 15th, 2026. It earned a First Class Honours equivalent grade (83%).

## Features
- Customer name & input menu validation
- Four repair service options with predefined prices
- Options €20 express service charge
- 10% student discount
- Itemised customer quotations
- In-memory storage of up to five quotation values
- Statistical summary reporting

## Technologies
Java | Scanner | CLI

## Technical Implementation
| Class | Responsibility
|---|---|
| ComputerRepairApp.java | User interface, validation & menu navigation |
| ComputerRepair.java | Pricing logic & calculations |

## Installation & Usage
This is a simple CLI-based Java application and can be run directly from the terminal on any machine that interprets Java.

## Example Quotation
| Item | Amount |
|---|---|
| Virus Removal | €60.00 |
| Express Service | €20.00 |
| Student Discount | -€8.00 |
| **TOTAL** | €72.00 |

## Screenshots

### Quotation Input & Output

![Quotation](screenshots/quotation.png)

### Quotation Summary Screen

![Summary](screenshots/summary.png)
