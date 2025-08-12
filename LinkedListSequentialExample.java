/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;
import java.util.LinkedList;
import java.util.ListIterator;

/**
 *
 * @author sandl
 */
public class LinkedListSequentialExample {
    

/**
 * Demonstrates LinkedList as a sequential collection for DSA
 */
    public static void main(String[] args) {
        // Create a LinkedList of Strings
        LinkedList<String> cities = new LinkedList<>();

        // Sequentially add elements (like an ordered list)
        cities.add("New York");
        cities.add("London");
        cities.add("Paris");
        cities.add("Tokyo");

        System.out.println("Original LinkedList: " + cities);

        // Add at specific index (like inserting in middle)
        cities.add(2, "Berlin");  // Insert at index 2
        System.out.println("After inserting Berlin at index 2: " + cities);

        // Accessing sequential elements
        System.out.println("City at index 3: " + cities.get(3));

        // Replacing an element
        cities.set(1, "Toronto"); // Replace London with Toronto
        System.out.println("After replacing index 1 with Toronto: " + cities);

        // Removing elements by index and value
        cities.remove(0); // Remove first
        cities.remove("Tokyo"); // Remove by value
        System.out.println("After removals: " + cities);

        // Iterate forward (sequentially)
        System.out.print("Sequential Iteration: ");
        for (String city : cities) {
            System.out.print(city + " -> ");
        }
        System.out.println("END");

        // Iterate backward using ListIterator
        System.out.print("Reverse Iteration: ");
        ListIterator<String> itr = cities.listIterator(cities.size());
        while (itr.hasPrevious()) {
            System.out.print(itr.previous() + " <- ");
        }
        System.out.println("START");
    }
}

