# Predator–Prey Simulation (Java)

This project is a simple **object-oriented predator–prey simulation** implemented in Java.
It models the interaction between **rabbits (prey)** and **foxes (predators)** on a 2D grid, focusing on movement, reproduction, and starvation dynamics.

The project was developed as part of an **Object-Oriented Programming (OOP)** course assignment.

---

## 🧠 Simulation Overview

- The environment is a **20×20 grid**.
- Each cell can contain:
  - one rabbit (`o`)
  - one fox (`x`)
  - or be empty (`_`)
- At the start of the simulation:
  - **100 rabbits** and **5 foxes** are placed randomly on the grid.
- The simulation advances in **discrete steps**.

At each step:
1. The current grid state is displayed.
2. The user presses **ENTER** to proceed.
3. Foxes move, hunt, reproduce, or starve.
4. Rabbits move, reproduce, or die if eaten.
5. A summary of births and deaths is printed.

---

## 🐇 Rabbits (Prey)

- Represented by the symbol `o`
- Move randomly to neighboring empty cells.
- Reproduce every **3 simulation steps**, if an empty neighboring cell exists.
- Can be eaten by foxes.
- If eaten, they are removed from the simulation.

---

## 🦊 Foxes (Predators)

- Represented by the symbol `x`
- Preferentially move to neighboring cells containing rabbits (hunting).
- If no rabbit is nearby, they move randomly.
- Reproduce every **8 simulation steps**, if an empty neighboring cell exists.
- If a fox fails to eat for **3 consecutive steps**, it dies from starvation and is removed.

---

## 📊 Step Statistics

After each simulation step, the program prints:
- Number of rabbits born
- Number of rabbits that died
- Number of foxes born
- Number of foxes that died

This allows easy tracking of population dynamics over time.

---

## 🧩 Project Structure

```
.
├── Simulation.java              // Program entry point (main)
├── PopulationSimulator.java     // Core simulation logic
├── Animal.java                  // Abstract base class
├── Rabbit.java                  // Rabbit behavior
├── Fox.java                     // Fox behavior (predator logic)
├── Grid.java                    // 2D grid representation
├── Cell.java                    // Individual grid cell
```

---

## ▶️ How to Run

Compile all Java files:

```bash
javac *.java
```

Run the simulation:

```bash
java Simulation
```

You will be prompted to enter the number of simulation steps.
Press **ENTER** after each step to continue.

---

## 🎯 Educational Focus

This project demonstrates:
- Object-oriented design and inheritance
- Encapsulation of behavior
- Interaction between objects in a simulated environment
- Separation of concerns (logic vs. visualization)
- Use of collections (`HashSet`, `ArrayList`)

---

## 📌 Notes

This is an educational project and not intended to model real-world ecological systems with scientific accuracy.
