package de.tha.prog2.praktikum.game.container;

import java.util.Arrays;

public  class Vector extends  AbstractContainer {
////
////	// Die Datenstruktur: Hält Objekte in einem Array 
////	
////	private Object [] Elements ;
////	private  int size ; // Actuelle Anzahl der Elemente im vector 
////	
////	// Initiale Größe dr Arrays
////	
////	private static final int Capacity = 10 ; 
////	
////	// Konstruktor ; 
////	
////	public Vector() {
////		
////		this.Elements = new Object[ Capacity];
////		
////		this.size = 0 ;
////	}
////
////	// Hilfsmethode zur dynamischen Erweiterung des Arrays
////	
////	private void ensureCapacity () {
////		
////		// Erweitert das Array, wenn der Container voll ist
////		
////		if (size == Elements.length) {
////			
////			int newCapacity = Elements.length;
////			Elements = Arrays.copyOf(Elements, newCapacity);
////		}
////	}
////	
////	@Override
////	
////	public boolean add(Object o) {
////		
////		// Sicherstellen, dass Platz vorhanden ist
////		
////        ensureCapacity();
////        
////        // Element hinzufügen
////        
////        Elements[size] = o;
////        size++;
////        return true; // Der Container hat sich geändert
////	}
////	@Override
////    public Object get(int i) {
////         
////        // aber die Standard Java-Kollektionen würden sie werfen. 
////		
////        // Wir fügen eine einfache Prüfung ein, um Abstürze zu vermeiden,
////		
////        // ohne die spezifischen Exceptions aus Blatt 3 vorwegzunehmen.
//////		
//////        if (i < 0 || i >= size) {
//////        	
//////        
//////            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
//////            
//////        }
//////        
////        return Elements[i];
////        
////    }
////
////    @Override
////    public int size() {
////    	
////    
////        return size;
////        
////    }
////
////    @Override
////    
////    public boolean remove(Object o) {
////    	
////    
////        // Entfernt die erste Instanz des Objekts (Blatt 1, Aufgabe 4.a)
////        for (int i = 0; i < size; i++) {
////        	
////        
////            if (Elements[i].equals(o)) {
////            	
////                // Das Element wurde gefunden. Verschieben der nachfolgenden Elemente.
////                
////                int numMoved = size - i - 1; 
////                
////                if (numMoved > 0) {
////                	
////                    System.arraycopy(Elements, i + 1, Elements, i, numMoved);
////                    
////                }
////                
////                // Größe verringern und das letzte Element auf null setzen
////                
////                Elements[--size] = null; 
////                
////                return true;
////            }
////        }
////        return false; // Element nicht gefunde
//    }
	
	
	   private Object[] elements;
	   
	    private int size;
	    

	    private static final int INITIAL_CAPACITY = 10;
	    

	    public Vector() {
	    	
	        elements = new Object[INITIAL_CAPACITY];
	        
	        size = 0;
	        
	    }
	    

	    // Vergrößert das Array um genau ein Element (wie im Blatt gefordert)
	    
	    private void ensureCapacity() {
	    	
	        if (size == elements.length) {
	        	
	            Object[] newArray = new Object[elements.length + 1];
	            

	            for (int i = 0; i < elements.length; i++) {
	            	
	                newArray[i] = elements[i];
	                
	            }
	            

	            elements = newArray;
	            
	        }
	        
	    }
	    

	    @Override
	    public boolean add(Object o) {
	    	
	        ensureCapacity();
	        
	        elements[size] = o;
	        
	        size++;
	        
	        return true;
	    }

	    @Override
	    public Object get(int i) {
	    	
	        return elements[i];
	        
	    }

	    @Override
	    public int size() {
	    	
	        return size;
	    }

	    @Override
	    public boolean remove(Object o) {
	    	
	        for (int i = 0; i < size; i++) {
	        	
	            if (elements[i].equals(o)) {
	            	

	                // Alle folgenden Elemente eine Position nach links schieben
	            	
	                for (int j = i; j < size - 1; j++) {
	                	
	                    elements[j] = elements[j + 1];
	                    
	                }

	                elements[size - 1] = null;
	                
	                size--;
	                
	                return true;
	                
	            }
	            
	        }
	        
	        return false;
	    }
}
