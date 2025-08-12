/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;
import java.util.LinkedHashSet;
import java.util.Iterator;

/**
 *
 * @author sandl
 */
public class LinkedHashSetExample {
    

    public static void main(String[] args) {
        // Create a LinkedHashSet of integers
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        // Adding elements (duplicates will be ignored)
        set.add(50);
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(30); // Duplicate, won't be added
        set.add(40);

        // Printing the set - order is preserved
        System.out.println("LinkedHashSet: " + set);

        // Checking for presence
        System.out.println("Contains 20? " + set.contains(20));
        System.out.println("Contains 100? " + set.contains(100));

        // Removing an element
        set.remove(10);
        System.out.println("After removing 10: " + set);

        // Iterating in insertion order
        System.out.print("Iterating (insertion order): ");
        for (int val : set) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Using iterator
        Iterator<Integer> it = set.iterator();
        System.out.print("Using Iterator: ");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
    }
}


