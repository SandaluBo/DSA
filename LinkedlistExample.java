/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;
import java.util.LinkedList;

/**
 *
 * @author sandl
 */
public class LinkedlistExample {
    
    public static void main(String[] args) {
        // Create a LinkedList of integers
        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);          // Add at end
        list.add(20);
        list.addFirst(5);      // Add at beginning
        list.addLast(25);      // Add at end

        // Printing the list
        System.out.println("LinkedList: " + list);

        // Accessing elements
        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());
        System.out.println("Element at index 2: " + list.get(2));

        // Removing elements
        list.removeFirst();    // Remove first element
        list.removeLast();     // Remove last element
        list.remove(1);        // Remove at index 1

        // Printing after removal
        System.out.println("After Removals: " + list);

        // Iterating through the list
        System.out.print("Final Elements: ");
        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}


