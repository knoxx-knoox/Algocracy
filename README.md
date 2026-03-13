# Algocracy

Algocracy is a small hobby project developed alongside an Object-Oriented Programming (OOP) course.  
The goal of the project was to experiment with object-oriented design while building a **text-driven game whose progression evolves based on algorithmic state changes**.

Rather than focusing on graphics or complex gameplay systems, the project explores how **game states and outcomes can be controlled through structured logic and algorithms**.

---

## Concept

The core idea behind Algocracy is a **text-based decision and state system**.

The game evolves depending on:
- the current **state of the game**
- **algorithmic decisions**
- **text events triggered by logic**

This approach allows the game to simulate a changing world using simple mechanics while focusing on **program structure and algorithmic control flow**.

---

## Features

- Text-based game logic
- Algorithm-driven state evolution
- Simple UI built with **Java Swing**
- Modular class structure for managing text and game windows
- Menu system and help interface

---

## Project Structure

```
Algocracy
│
├── src/algocracy
│   ├── Main.java
│   ├── MainMenu.java
│   ├── GameWindow.java
│   ├── HelpWindow.java
│   └── TextManager.java
│
├── build.xml
└── nbproject/
```
- Open the project in your preferred Java IDE  
(NetBeans was used during development)

- Build and run the project

Or compile manually:

```
javac src/algocracy/*.java
java algocracy.Main
```

---

## Purpose of the Project

This project was created mainly to:

- Practice **object-oriented programming**
- Experiment with **state-driven game logic**
- Build a small application using **Java Swing**
- Explore how algorithms can control narrative/game flow
- Mainly just to have fun with a idea

---

## Future Improvements

Possible directions for expanding the project:

- More complex state systems
- Procedural event generation
- Save/load game state
- Improved UI
- Expanded algorithmic decision systems

---

## Disclaimer

This project was developed as a **personal hobby project during an OOP course** and serves primarily as an educational experiment rather than a fully polished game. So do not expect a masterpiece out of it.
