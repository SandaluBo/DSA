/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;
  import java.util.PriorityQueue;
/**
 *
 * @author sandl
 */
public class PriorityQueueExample {
  
    public static void main(String[] args) {
        // Create a min-heap PriorityQueue of integers
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add elements
        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(20);

        // Print PriorityQueue (internal order not guaranteed)
        System.out.println("PriorityQueue (min-heap): " + pq);

        // Peek at the top (smallest) element
        System.out.println("Top element (peek): " + pq.peek());

        // Poll elements in ascending order
        System.out.print("Polling elements: ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}

