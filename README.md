# IV1350 – Object Oriented Design  
## Seminar 4 – Implementation  

This repository contains the implementation for Seminar 4 in the IV1350 course. It builds on the Seminar 3 solution and introduces exception handling and additional design patterns.

## Project Members  
- Milan Petrovic
- Ivan Petrovic

The program is structured into five layers:  
- **startup** – Contains the `Main` class with the entry point of the program.  
- **view** – Contains the `View` class, representing the user interface, as well as observer implementations for the Observer pattern.  
- **controller** – Contains the `Controller` class, which handles program flow and coordination.  
- **model** – Contains domain objects and business logic, including the Observer interface.  
- **integration** – Contains external system interfaces and registry handling.  

The project implements:  
- Exception handling for error situations, including simulated database failures and missing data cases  
- The Observer pattern with multiple observer implementations in the View layer for repair order updates  
- Additional design patterns: Singleton, Strategy, and Factory
