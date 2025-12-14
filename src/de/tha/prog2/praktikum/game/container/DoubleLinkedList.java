package de.tha.prog2.praktikum.game.container;

import java.util.*;



public class DoubleLinkedList extends AbstractContainer {
	
	// Innere Klasse zur Repräsentation eines Listenelements (Node)
	
    private class Node {
    	
        // Die gespeicherten Daten
    	
        public Object data;
        
        // Verweis auf das vorherige Element (prev)
        
        public Node prev; 
        
        // Verweis auf das nachfolgende Element (next)
        
        public Node next; 
        

        public Node(Object data) {
        	
            this.data = data;
        }
        
        // Konstruktor für den Dummy-Head (data ist null)
        
        public Node() {
        	
            this(null);
            
        }
    }
    
    // Das Dummy-Element (Head). Es darf niemals null sein.
    
    private Node head; 
    
    
    // Zähler für die Anzahl der Elemente
    
    private int size; 
    
    /**
     * Konstruktor: Initialisiert die leere Liste mit dem Dummy-Head.
     * 
     */
    public DoubleLinkedList() {
    	
        // Erstellen des Dummy-Elements
    	
        this.head = new Node(); 
        
        
        // Initialisierung: Head zeigt auf sich selbst (leere Liste)
        
        this.head.next = head; 
        
        this.head.prev = head;
        
        this.size = 0;
    }
    
    /**
     * Hilfsmethode, um die Node an einem bestimmten Index zu finden.
     * 
     * @param i Der Index des Elements (0-basiert).
     * 
     * @return Die Node an der Position i.
     * 
     */
    
    private Node getNode(int i) {
        // Strikte Einhaltung von Blatt 1: Keine eigenen Exceptions.
    	
        // IndexOutOfBoundsException wird von Java geworfen, falls i ungültig ist.
    	
        if (i < 0 || i >= size) {
        	
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
            
        }
        
        Node current = head.next; // Startet beim ersten echten Element
        
        for (int j = 0; j < i; j++) {
        	
            current = current.next;
            
        }
        return current;
    }

    /**
     * Fügt ein Element am Ende der Liste hinzu.
     */
    @Override
    
    public boolean add(Object o) {
    	
        // Die neue Node, die eingefügt werden soll
    	
        Node newNode = new Node(o);
        
        // Das Element, das aktuell am Ende steht (der Vorgänger des Dummy-Heads)
        
        Node lastNode = head.prev; 
        
        // 1. Verweise der neuen Node setzen:
        
        newNode.next = head;      // Neuer Node.next zeigt auf Head
        
        newNode.prev = lastNode;  // Neuer Node.prev zeigt auf das alte letzte Element
        
        
        
        // 2. Verweise der Nachbarn anpassen:
        
        lastNode.next = newNode;  // Das alte letzte Element.next zeigt auf die neue Node
        
        head.prev = newNode;      // Head.prev zeigt auf die neue Node
        
        
        // Größe erhöhen
        
        size++;
        
        return true; 
        
    }

    /**
     * Gibt das Element an Index i zurück.
     * 
     */
    @Override
    public Object get(int i) {
    	
        // Nutzt die Hilfsmethode zur Lokalisierung der Node
    	
        Node node = getNode(i);
        
        return node.data;
        
    }

    /**
     * Gibt die aktuelle Größe der Liste zurück.
     * 
     */
    @Override
    
    public int size() {
    	
        return size;
    }

    /**
     * Entfernt die erste Instanz des Objekts aus der Liste.
     * 
     */
    @Override
    
    public boolean remove(Object o) {
    	
        Node current = head.next;
   
        // Durchläuft die Liste, bis wir wieder beim Head ankommen (zyklische Liste)
        
        while (current != head) {
        	
            
            // Prüfung auf Gleichheit
        	
            if (current.data.equals(o)) {
            	
                // Das Element wurde gefunden.
            	
                
                // 1. Nachbarverweise anpassen, um 'current' zu überspringen:
            	
                current.prev.next = current.next; // Vorgänger.next zeigt auf Nachfolger
                
                current.next.prev = current.prev; // Nachfolger.prev zeigt auf Vorgänger
                
                
                // 2. Node aufräumen (optional, für Garbage Collection)
                
                current.prev = null;
                
                current.next = null;
                
                current.data = null;
                
                // 3. Größe verringern und erfolgreich beenden
                
                size--;
                
                return true; 
            }
            
            current = current.next;
        }
        
        return false; // Element nicht gefunden
        
    }
    
    // Die Methoden von AbstractContainer (equals, toString) und die Default-Methoden 
    
    // des Interfaces (isEmpty, clear, etc.) werden geerbt/verwendet.
    

	
}
