Comparable Shapes

Object-Oriented Programming with Java (1BCS302)

Project Title: Comparable Shapes
Language: Java
Concepts: Interfaces, "Comparable", "compareTo()", Arrays, Sorting

1. Team Details

- Student Name: [Murtaj M Mulla]
- USN: [2BL25CS062]
- Branch: Computer Science and Engineering
- Subject: Object-Oriented Programming with Java

2. Problem Statement

Develop a Java application in which different geometric shapes implement a common comparison interface. The program should compare shapes based on their areas and sort a mixed collection of shapes from smallest to largest.

3. Objectives

- To understand the concept of interfaces in Java.
- To implement the "Comparable" interface.
- To understand the working of the "compareTo()" method.
- To calculate the areas of different geometric shapes.
- To sort different shape objects based on their areas.

4. OOP Concepts and Where They Appear

Concept| Where It Appears
Interface| "ComparableShape" interface
Inheritance| Shape classes implement "ComparableShape"
Method Overriding| "area()" and "getName()" methods
Polymorphism| Different shape objects stored in one array
Comparable| Used to compare shapes
Sorting| "Arrays.sort()" sorts shapes by area

5. Classes and Their Responsibilities

- ComparableShape: Defines the common interface and comparison logic.
- Circle: Calculates the area of a circle.
- Rectangle: Calculates the area of a rectangle.
- Triangle: Calculates the area of a triangle.
- Main: Creates shape objects, displays areas, and sorts them.

6. Requirements

- Java Development Kit (JDK 27 or compatible version)
- Visual Studio Code
- Java Extension Pack for VS Code (optional)

7. Compile and Run

Open the terminal inside the "src" folder.

Compile:

javac Main.java

Run:

java Main

8. Sample Output

Before Sorting:

Circle : 78.54
Rectangle : 50.00
Triangle : 24.00
Circle : 28.27
Rectangle : 12.00

After Sorting (Smallest to Largest):

Rectangle : 12.00
Triangle : 24.00
Circle : 28.27
Rectangle : 50.00
Circle : 78.54

9. Project Folder Structure

ComparableShapes/
│
├── src/
│   └── Main.java
│
├── output/
│   └── output.txt
│
├── report/
│   └── Comparable_Shapes_Report.md
│
├── .gitignore
└── README.md

10. Working of the Project

1. The program creates different geometric shape objects.
2. Each shape calculates its area using the "area()" method.
3. The "compareTo()" method compares two shapes based on their areas.
4. The "Arrays.sort()" method sorts all shapes in ascending order.
5. The sorted shapes and their areas are displayed.

11. Advantages

- Demonstrates practical use of Java interfaces.
- Supports sorting of different types of objects.
- Reduces code duplication through a common interface.
- Makes the program easy to understand and extend.

12. Conclusion

The Comparable Shapes project demonstrates how Java interfaces and the "Comparable" interface can be used to compare and sort different objects. By implementing the "compareTo()" method, geometric shapes can be arranged according to their areas from smallest to largest.

This project helps in understanding interfaces, polymorphism, method overriding, and object sorting in Java.

---

Project: Comparable Shapes
Subject: Object-Oriented Programming with Java (1BCS302)