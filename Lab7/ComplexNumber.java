package Lab7;

import java.util.Scanner;

class Complex {
    // Data members
    double real;
    double imaginary;

    // 1. Default Constructor (No arguments)
    Complex() {
        this.real = 0.0;
        this.imaginary = 0.0;
    }

    // 2. Parameterized Constructor (Overloaded)
    Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Method to add two Complex objects
    // It takes another Complex object as a parameter and returns the sum as a new Object
    Complex add(Complex other) {
        double newReal = this.real + other.real;
        double newImaginary = this.imaginary + other.imaginary;
        return new Complex(newReal, newImaginary);
    }

    // Method to display the Complex number
    void display() {
        System.out.println(this.real + " + " + this.imaginary + "i");
    }
}

public class ComplexNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Creating first object using Parameterized Constructor ---
        System.out.println("Enter real and imaginary parts for First Number:");
        double r1 = scanner.nextDouble();
        double i1 = scanner.nextDouble();
        Complex c1 = new Complex(r1, i1);

        // --- Creating second object using Parameterized Constructor ---
        System.out.println("Enter real and imaginary parts for Second Number:");
        double r2 = scanner.nextDouble();
        double i2 = scanner.nextDouble();
        Complex c2 = new Complex(r2, i2);

        // --- Performing Addition ---
        // c3 will hold the result of c1 + c2
        Complex c3 = c1.add(c2);

        // --- Displaying Results ---
        System.out.println("\nFirst Complex Number: ");
        c1.display();

        System.out.println("Second Complex Number: ");
        c2.display();

        System.out.println("Sum (Addition): ");
        c3.display();
        
        scanner.close();
    }
}
