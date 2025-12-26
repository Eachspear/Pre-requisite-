package core;
//-------------------- ENCAPSULATION --------------------
class Person {
 private String name;   // private variable
 private int age;

 // Constructor
 Person(String name, int age) {
     this.name = name;
     this.age = age;
 }

 // Getters & Setters (data hiding)
 public String getName() {
     return name;
 }

 public int getAge() {
     return age;
 }

 public void setAge(int age) {
     this.age = age;
 }

 public void showInfo() {
     System.out.println("Name: " + name + ", Age: " + age);
 }
}

//-------------------- INHERITANCE + OVERRIDING --------------------
class Student extends Person {

 private String course;

 Student(String name, int age, String course) {
     super(name, age);  // calling parent constructor
     this.course = course;
 }

 // Method overriding
 @Override
 public void showInfo() {
     System.out.println("Name: " + getName() + ", Age: " + getAge() + ", Course: " + course);
 }
}

//-------------------- ABSTRACTION --------------------
abstract class Vehicle {
 abstract void start();  // abstract method
 void stop() {
     System.out.println("Vehicle stopped.");
 }
}

class Car extends Vehicle {
 @Override
 void start() {
     System.out.println("Car starts with a key.");
 }
}

//-------------------- INTERFACE --------------------
interface Printable {
 void printDetails();
}

class Book implements Printable {
 String title;

 Book(String title) {
     this.title = title;
 }

 public void printDetails() {
     System.out.println("Book Title: " + title);
 }
}

//-------------------- POLYMORPHISM (OVERLOADING) --------------------
class Calculator {
 int add(int a, int b) {
     return a + b;
 }

 double add(double a, double b) {
     return a + b;  // overloaded method
 }
}

//-------------------- MAIN CLASS --------------------
public class oops_demo {
 public static void main(String[] args) {

     System.out.println("----- ENCAPSULATION & INHERITANCE -----");
     Student s = new Student("Mohit", 20, "Computer Engineering");
     s.showInfo();  // overridden method

     System.out.println("\n----- ABSTRACTION -----");
     Vehicle v = new Car();   // abstraction through reference
     v.start();
     v.stop();

     System.out.println("\n----- INTERFACE -----");
     Printable p = new Book("Operating Systems");
     p.printDetails();

     System.out.println("\n----- POLYMORPHISM (OVERLOADING) -----");
     Calculator calc = new Calculator();
     System.out.println("Add ints: " + calc.add(10, 20));
     System.out.println("Add doubles: " + calc.add(2.5, 4.7));
 }
}
