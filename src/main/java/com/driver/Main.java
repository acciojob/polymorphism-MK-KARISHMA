package com.driver;

public class Main {

    // Task 1: Create Product class inside Main class
    static class Product {

        // Task 3: Method with two integer parameters
        public int product(int x, int y) {
            return x * y;
        }

        // Task 4: Overloaded method with three integer parameters
        public int product(int x, int y, int z) {
            return x * y * z;
        }

        // Task 5: Overloaded method with two double parameters
        public double product(double x, double y) {
            return x * y;
        }
    }

    public static void main(String[] args) {

        // Task 2: Create Product object
        Product p = new Product();

        // Calling first method
        int result1 = p.product(10, 20);

        // Calling second overloaded method
        int result2 = p.product(10, 20, 30);

        // Calling third overloaded method
        double result3 = p.product(10.5, 20.5);

        System.out.println("Product of two integers: " + result1);
        System.out.println("Product of three integers: " + result2);
        System.out.println("Product of two doubles: " + result3);
    }
}
