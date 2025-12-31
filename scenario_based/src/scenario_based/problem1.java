package scenario_based;

import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

// Product class
class Product {
    private String name;
    private double price;

    // Constructor
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Method to display product details
    public void showDetails() {
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
    }
}

// Main class
public class problem1 {
    public static void main(String[] args) {
        try {
            // 1. Load the Product class dynamically (use package.className)
            Class<?> productClass = Class.forName("scenario_based.Product");

            // 2. Get the constructor with parameters (String, double)
            Constructor<?> constructor = productClass.getConstructor(String.class, double.class);

            // 3. Create an instance of Product using reflection
            Object productObj = constructor.newInstance("Laptop", 55000.0);

            // 4. Get the showDetails() method
            Method showMethod = productClass.getMethod("showDetails");

            // 5. Invoke the method dynamically
            showMethod.invoke(productObj);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
}
