# OOP – Top 4 Concepts (Java)

This repository explains the **four main Object-Oriented Programming (OOP) concepts**
in a **clear, organized, and beginner-friendly manner**, using **simple Java examples**.

Ideal for **university students**, **beginners**, and **OOP revision**.

---

## 📌 Top 4 OOP Concepts

1. Abstraction  
2. Encapsulation  
3. Inheritance  
4. Polymorphism  

---

## 1️⃣ Abstraction

### What is Abstraction?
Abstraction means **hiding implementation details** and showing **only essential features**.

👉 Focuses on **what an object does**, not **how it works internally**.

### Java Example
```java
abstract class Vehicle {
    abstract void start();
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
    }
}

## 2️⃣ Encapsulation

class Person {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

## 3️⃣ Inheritance

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

## 4️⃣ Polymorphism

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

🛠 Technologies Used
Java
Object-Oriented Programming (OOP)

✍️ Author
Dulana Chathurma
BSc (Hons) Software Engineering
University of Kelaniya

