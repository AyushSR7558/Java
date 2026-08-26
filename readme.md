# Introduction to Java

## Class

A **class** is a **blueprint (template)** used to create objects.

It defines the **structure** and **behavior** that all objects of that class will share.

> **Note:** A class itself does **not** allocate memory for its instance variables. Memory is allocated only when an object is created.

### Components of a Class

### 1. Attributes (Fields)
Variables that store the **state** (data) of an object.

```java
class Car {
    String brand;
    int speed;
}
```

### 2. Methods
Functions that define the **behavior** or **actions** an object can perform.

```java
class Car {
    void start() {
        System.out.println("Car started");
    }
}
```

---

## Object

An **object** is a **self-contained instance of a class**.

It contains:
- Data (attributes)
- Behavior (methods)

Unlike a class, **memory is allocated for an object**.

Objects interact with one another to perform tasks.

### Creating an Object

```java
ClassName objectName = new ClassName();
```

### Example

```java
Car myCar = new Car();
```

Here:
- `Car` → Class
- `myCar` → Object (reference variable)
- `new Car()` → Creates the actual object in memory

---

## Constructor

A **constructor** is a special method used to **initialize objects**.

### Properties

- Has the **same name as the class**
- Has **no return type** (not even `void`)
- Automatically called when an object is created using `new`

### Example

```java
class Car {

    Car() {
        System.out.println("Car object created");
    }

}
```

---

## Access Modifiers

Access modifiers control the visibility of classes, methods, and variables.

| Modifier | Accessible From |
|----------|-----------------|
| `public` | Anywhere |
| `private` | Only within the same class |
| `protected` | Same package and subclasses |

Example:

```java
public class Car {
    private int speed;
}
```

---

# `new` Keyword

When we use the `new` keyword, Java performs the following steps:

1. Allocates memory for the object in the **Heap Memory**.
2. Calls the object's constructor.
3. Returns a **reference** to the newly created object.

Example:

```java
Car myCar = new Car();
```

Internally:

```
Heap Memory
+-------------------+
|     Car Object    |
+-------------------+
        ▲
        |
      myCar
```

`myCar` does **not** store the object itself.

It stores a **reference (address)** pointing to the object stored in heap memory.

---

# Why Do We Use Classes and Objects?

## 1. Encapsulation

Classes combine **data** and the **methods** that operate on that data into a single unit.

```java
class BankAccount {
    double balance;

    void deposit(double amount) {
        balance += amount;
    }
}
```

---

## 2. Reusability

A single class can be used to create multiple objects.

```java
Student s1 = new Student();
Student s2 = new Student();
Student s3 = new Student();
```

All objects share the same structure but have different data.

---

## 3. Modularity

Large programs can be divided into smaller, manageable classes.

Instead of writing everything in one file:

```
Student.java
Teacher.java
Course.java
Library.java
```

Each class has a specific responsibility, making the code easier to maintain.

---

## 4. Scalability

Object-Oriented Programming (OOP) makes it easier to:

- Add new features
- Modify existing code
- Maintain large codebases

---

## 5. Modeling Real-World Entities

Objects represent real-world entities such as:

- Car
- Student
- Employee
- Bank Account
- Mobile Phone

Each object has:

- **State** (attributes)
- **Behavior** (methods)

Example:

```text
Car

State:
- Brand
- Color
- Speed

Behavior:
- Start()
- Stop()
- Accelerate()
```

Representing real-world entities as software objects makes programs easier to understand, design, and maintain.

## Java Identifiers
An identifier is just a name given to variable, function, package, interface, etc.

**Rules for Identifiers**
- There are certain rules which must be followed. Otherwise you will get compile time error.
- The only allowed characters for identifiers are all
  alphanumeric characters([A-Z],[a-z],[0-9]), ‘$‘(dollar sign)
  and ‘_‘ (underscore).
- Identifiers should not start with digits([0-9]). For example
  “123coep” is not a valid Java identifier.
- Reserved Words can’t be used as an identifier. For example
  “int while = 20;” is an invalid statement as a while is a
  reserved word. There are 53 reserved words in Java.

## Reserved Words
Every language reserve some word to define the funcationality of the language.
There words are called as the reserved words.
These can be briefly classified into two categories: keywords and literals.


- Keywords define funcationality.
- Literals define value.

Java is static & strongly type language.
- Static : Data types are checked at the compile time.
- Strongly: strictly enforces type rules without implicit type conversions.


## Data Types
- Primitive Datatype: Single Valued and do not have any special capabilities.
![img.png](img.png)
- Non Primitive Datatype: Store the address of variable value.
- e.g String, 

## Non Primitive Data Types
### String
- Array of character
- Diff btw array of char and string is that string is designed to hold a sequence of char as a single variable whereas char array is the collection of seperate char-type entity
- Unlike C/C++, Java String are not terminated with NULL character.
- e.g String s = "COEP", String s = new STRING("COEP");

### Array
- Array is a group of likely-typed variable that are refered to by the same naem.
- All array are dynamically allocated
- We can use different function on it

## Types of Variable
### Local Variable
- Defined within a block or method or constructor is called a local variable.
- The local variable is created at the time of the decleration and destroyed after exiting from the block
or when the call return from the fucntion.
- We can only access the variable within the block.
- Initalizing the variable is mandatory before using it in defined scope;
  - You can initialize it anywhere btw the first use and declearation. That's now the problem the only problem is that it should be initalized before it is being used.

### Instance Variable
- Instance variable are non-static variable and are declared in class outside of any method, constructor, or block
- Variable are created when the object is created the variable is destroyed when the block is destroyed.
- Initialization is not mandatory.
- If not initialize default value is assigned automatically.
- 



---

# Java Platform Independence

Java follows the principle:

> **Write Once, Run Anywhere (WORA)**

Java source code is **compiled into Bytecode**, which is **machine-independent**.

That same bytecode can run on any operating system that has a compatible **Java Virtual Machine (JVM)**.

```
Java Source Code
       │
       ▼
   Bytecode (.class)
       │
       ▼
 JVM (Windows / Linux / macOS)
       │
       ▼
 Machine Code
```

---

# How Java Code is Executed

### Step 1: Write Java Source Code

Create a file with the `.java` extension.

```
Hello.java
```

---

### Step 2: Compilation

The Java compiler (`javac`) converts the source code into **Bytecode**.

```
Hello.java
      │
      ▼
 javac compiler
      │
      ▼
Hello.class
```

The generated `.class` file contains **Bytecode**, which is platform-independent.

---

### Step 3: Execution

The JVM loads the bytecode and executes it.

```
Hello.class
      │
      ▼
     JVM
      │
      ▼
Machine Code
      │
      ▼
Program Output
```

The JVM is platform-specific (different implementations for Windows, Linux, macOS), but it understands the same bytecode.

---

# Complete Java Execution Flow

```text
Developer
    │
    ▼
Writes Java Source Code (.java)
    │
    ▼
javac Compiler
    │
    ▼
Bytecode (.class)
    │
    ▼
Java Virtual Machine (JVM)
    │
    ▼
Machine Code
    │
    ▼
CPU Executes Instructions
    │
    ▼
Program Output
```

---

# Summary

| Concept | Description |
|----------|-------------|
| **Class** | Blueprint/template for creating objects |
| **Object** | Instance of a class with allocated memory |
| **Constructor** | Special method used to initialize objects |
| **Attributes** | Variables that store an object's state |
| **Methods** | Functions that define an object's behavior |
| **Access Modifiers** | Control visibility of members (`public`, `private`, `protected`) |
| **`new` Keyword** | Allocates memory, calls the constructor, and returns an object reference |
| **Encapsulation** | Combines data and methods into a single unit |
| **Reusability** | One class can create multiple objects |
| **Modularity** | Divides large programs into manageable classes |
| **Scalability** | Makes software easier to extend and maintain |
| **WORA** | Write Once, Run Anywhere |
| **Bytecode** | Platform-independent code generated by the Java compiler |
| **JVM** | Executes bytecode by converting it into machine code |