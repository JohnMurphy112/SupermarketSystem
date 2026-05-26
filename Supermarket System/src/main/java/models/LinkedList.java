package models;

// A generic singly linked list class that stores elements of any type T
public class LinkedList<T> {
    private Node<T> head = null;  // Pointer to the first node in the list
    private int size;             // Tracks the number of elements in the list

    // Returns the number of elements currently in the list
    public int getSize() {
        return size;
    }

    // Returns true if the list is empty (i.e., size == 0)
    public boolean isEmpty() {
        return size == 0;
    }

    // Removes all elements from the list
    public void clear() {
        head = null;  // Remove reference to the first node
        size = 0;     // Reset size counter
    }

    // Retrieves the element at a specific index (0-based)
    public T get(int index) {
        // Return null if index is out of bounds
        if (index < 0 || index >= size) {
            return null;
        }
        // Traverse from head to the target index
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;  // Return the data stored in the node
    }

    // Constructor to initialize an empty list
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Appends an element to the end of the list
    public void add(T data) {
        Node<T> node = new Node<>(data);  // Create a new node
        if (head == null) {
            head = node;  // If list is empty, new node becomes head
        } else {
            Node<T> current = head;
            // Traverse to the last node
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;  // Link last node to new node
        }
        size++;  // Increment the list size
    }

    // Prints the content of the list from head to tail
    public void printList() {
        Node<T> temp = head;
        // Print each element except the last
        while (temp.next != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        // Print the last element
        System.out.println(temp.data);
    }

    // Adds a new element at the beginning of the list
    public void addStart(T data) {
        Node<T> n = new Node<>(data);  // Create a new node
        n.next = head;  // Point new node to current head
        head = n;       // Update head to new node
        size++;         // Increase list size
    }

    // Inserts an element at a specified index
    public void addAtIndex(int index, T data) {
        Node<T> node = new Node<>(data);
        if (index == 0) {
            // Insert at the beginning if index is 0
            addStart(data);
        } else {
            Node<T> n = head;
            // Traverse to the node just before the target index
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }
            // Insert new node in between
            node.next = n.next;
            n.next = node;
            size++;  // Increase size only if not inserted at index 0
        }
    }

    // Removes the node at a given index
    public void delete(int index) {
        if (index == 0) {
            // Remove head node
            head = head.next;
        } else {
            Node<T> n = head;
            // Traverse to the node before the one to delete
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }
            // Skip the target node
            Node<T> n1 = n.next;
            n.next = n1.next;
        }
        size--;  // Decrease the size after deletion
    }
}
