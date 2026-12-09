# oopj-microproject-48
# Game Characters – Advanced OOP Concepts

**Project Title:** Game Characters Using Abstract Classes, Method Overriding and Runtime Polymorphism

**Assigned Statement:** Game Characters – Advanced Abstract Classes, Overriding and Runtime Polymorphism

**Statement Number:** 48

## 1. Team Members

| Sl. No. | Name | USN | GitHub Username |
|---|---|---|---|
| 1 | Ashwini Shivashankar Bhapri | 2BL25CS027 | asbhapri-lab |
## 2. Problem Statement

The objective of this project is to develop a Java-based game character system using Object-Oriented Programming concepts.

The system consists of three different game characters: Warrior, Mage and Archer. Each character has its own attacking ability.

An abstract class named GameCharacter acts as the base class for all characters. The Warrior, Mage and Archer classes inherit from this abstract class and implement their own attack() methods.

The project demonstrates abstract classes, method overriding and runtime polymorphism in Java.

## 3. OOP Concepts Used

| OOP Concept | Description | File/Class |
|---|---|---|
| Abstract Class | Provides a common structure for all game characters and contains an abstract attack() method. | GameCharacter.java |
| Method Overriding | Each character provides its own implementation of the attack() method. | Warrior.java, Mage.java, Archer.java |
| Runtime Polymorphism | The method executed depends on the actual object at runtime, even when using a parent class reference. | Main.java |

## 4. Compilation and Execution

**Requirements:**
- Java Development Kit (JDK)
- VS Code or any Java IDE

**Step 1: Compile the program**

```bash
javac src/*.java
```

**Step 2: Move into the src folder**

```bash
cd src
```

**Step 3: Run the program**

```bash
java Main
```

## 5. Sample Input and Expected Output

**Sample Input:**

No user input is required. The program creates Warrior, Mage and Archer objects directly.

**Expected Output:**

```text
===== GAME CHARACTERS =====

Warrior attacks using a sword!

Mage attacks using magic!

Archer attacks using a bow and arrow!
```

*Note: The expected output should be updated to match the actual program output.*
