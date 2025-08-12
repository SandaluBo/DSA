/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;
import java.util.HashSet;

/**
 *
 * @author sandl
 */
public class HashsetExample {
    
    public static void main(String[] args) {
        // Create a HashSet of integers
        HashSet<Integer> set = new HashSet<>();

        // Adding elements
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20);  // Duplicate, won't be added

        // Printing the HashSet
        System.out.println("HashSet: " + set);

        // Checking if an element exists
        System.out.println("Contains 20? " + set.contains(20));
        System.out.println("Contains 40? " + set.contains(40));

        // Removing an element
        set.remove(10);
        System.out.println("After removing 10: " + set);

}}
