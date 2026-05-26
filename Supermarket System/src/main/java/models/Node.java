package models;

// A generic node class for a singly linked list
public class Node<T> {
    Node<T> next;
    T data;

    // Constructor initializes the node with data and sets next to null
    public Node(T data) {
        this.next = null;
        this.data = data;
    }
}