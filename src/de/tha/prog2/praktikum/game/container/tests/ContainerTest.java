package de.tha.prog2.praktikum.game.container.tests;

import de.tha.prog2.praktikum.game.container.*;

public class ContainerTest  {
	

	public static void test (Container  c ) {
//		
//		System.out.println(container.getClass().getSimpleName());
//		
//		
//		 // 1.Initialer zustand testen 
//		
//		System.out.println("\n Initialer test");
//		
//		System.out.println("Größe : "+container.size());
//		
//		System.out.println("is leer ? : "+container.isEmpty());
//		
//		System.out.println(container.toString());
//			
//		// 2. element hinzufugen
//		
//		String  Obj1 = " Element 1 ";
//		
//		String  Obj2 = " Element 2 ";
//		
//		 // Fügen wir elemente Hinzu 
//		
//		System.out.println( "heinfüge der Elementen ");
//		
//		container.add(Obj1);
//		
//		container.add(Obj2);
//		
//		container.add(Obj1);
//		
//		 //3.status
//		
//		System.out.println("Größe : "+container.size());
//		
//		System.out.println("is leer ? : "+container.isEmpty());
//		
//		System.out.println(container.toString());
//		
//		
//		System.out.println("\n[get() und contains() Test]");
//		
//        System.out.println("Element an Index 1: " + container.get(1)); // Sollte "Element B" sein
//        
//        System.out.println("Enthält 'Element 1': " + container.contains(Obj1)); // Sollte true sein
//        
//        System.out.println("Enthält 'Element 2': " + container.contains("Element C")); // Sollte false sein
//		
//	
//		
//		 // 4. toArray-Methode testen
//        
//        System.out.println("\n[toArray() Test]");
//        
//        Object[] array = container.toArray();
//        
//        System.out.println("Array-Länge: " + array.length);
//        
//        System.out.println("Erstes Array-Element: " + array[0]);
//
//        // 5. remove-Methode testen
//        
//        System.out.println("\n[remove() Test]");
//        
//        // Entfernt die erste Instanz von objA (Index 0)
//        
//        System.out.println("Entferne 'Element A' (Rückgabe): " + container.remove(Obj1)); // Sollte true sein
//        
//        System.out.println("Größe: " + container.size()); // Sollte 2 sein
//        
//        System.out.println(container.toString());
//        
//     // 6. equals-Methode testen (Hier benötigen wir einen zweiten Container!)
//        // In der Praxis würden Sie hier einen zweiten Container (z.B. Vector oder DoubleLinkedList)
//        // mit identischen Inhalten erstellen und dann container.equals(zweiterContainer) aufrufen.
//        // Da wir hier nur das Interface testen können, überspringen wir den direkten equals-Test 
//        // und prüfen dies später in der main-Methode mit konkreten Implementierungen.
//        
//        // 7. clear-Methode testen
//        
//        System.out.println("\n[clear() Test]");
//        
//        container.clear();
//        
//        System.out.println("Größe nach clear: " + container.size()); // Sollte 0 sein
//        
//        System.out.println("Ist leer: " + container.isEmpty()); // Sollte true sein
//        
//        System.out.println("toString nach clear:\n" + container.toString());
//        
//        
//        System.out.println("--- Testlauf beendet ---\n");
//    }
		
	
//	public static void performContainerTests(Container container) {
//        
//        System.out.println("==============================================");
//        
//        System.out.println(">>> START TESTLAUF FÜR: " + container.getClass().getSimpleName() + " <<<");
//        
//        System.out.println("==============================================");
//        
//        
//        // 1. Initialer Zustand testen (testet Default-Implementierung von isEmpty())
//        
//        System.out.println("\n[1. Initialer Zustand]");
//        
//        System.out.println("Größe: " + container.size());
//        
//        System.out.println("Ist leer (Default-Impl): " + container.isEmpty()); 
//        
//        System.out.println("toString (AbstractContainer):\n" + container.toString());
//        
//        
//        // Testdaten (müssen für equals() und remove() konsistent sein)
//        String objA = "Affe";
//        
//        String objB = "Biber";
//        
//        // 2. Elemente hinzufügen (add)
//        System.out.println("\n[2. Elemente hinzufügen]");
//        
//        container.add(objA);
//        
//        container.add(objB);
//        
//        container.add(objA); // Duplikat hinzufügen [cite: 242]
//        
//        // Status nach Hinzufügen ausgeben
//        
//        System.out.println("Größe nach Hinzufügen: " + container.size()); 
//        
//        System.out.println("toString (AbstractContainer):\n" + container.toString());// [cite: 231]
//
//        // 3. get-Methode und contains-Methode testen
//        
//        System.out.println("\n[3. get() und contains() Test]");
//        
//        System.out.println("Element an Index 1: " + container.get(1)); 
//        
//        System.out.println("Enthält 'Affe' (Default-Impl): " + container.contains(objA)); 
//        
//        System.out.println("Enthält 'Zebra' (Default-Impl): " + container.contains("Zebra")); 
//        
//        
//        // 4. toArray-Methode testen (testet Default-Implementierung von toArray())
//        
//        System.out.println("\n[4. toArray() Test]");
//        
//        Object[] array = container.toArray();
//        
//        System.out.println("Array-Länge (Default-Impl): " + array.length);
//        
//        System.out.println("Array-Inhalt Index 0: " + array[0]);
//        
//        
//        // 5. remove-Methode testen
//        System.out.println("\n[5. remove() Test]");
//        
//        System.out.println("Entferne 'Affe' (Rückgabe): " + container.remove(objA)); 
//        
//        System.out.println("Größe: " + container.size());
//        
//        System.out.println("toString nach remove:\n" + container.toString());
//        
//        
//        // 6. equals-Methode testen (testet AbstractContainer.equals()) [cite: 230]
//        
//        System.out.println("\n[6. equals() Test (AbstractContainer)]");
//        
//        
//        // Erstellen einer zweiten Instanz desselben Typs mit gleichem Inhalt
//        
//        Container identicalContainer;
//        
//        try {
//        	
//            identicalContainer = container.getClass().getDeclaredConstructor().newInstance();
//            
//        } catch (Exception e) {
//        	
//            System.out.println("Fehler beim Erstellen des Vergleichs-Containers: " + e.getMessage());
//            
//            return;
//        }
//
//        // Inhalt im Vergleichs-Container manuell nachbilden: Der Container enthält aktuell: Biber, Affe
//        
//        identicalContainer.add(objB);
//        
//        identicalContainer.add(objA);
//        
//        // Test 6a: Gleicher Inhalt
//        System.out.println("Gleicher Inhalt? (Erwartet: true): " + container.equals(identicalContainer)); 
//        
//
//        // Test 6b: Ungleicher Inhalt
//        identicalContainer.add("Cesar"); 
//        
//        System.out.println("Ungleicher Inhalt? (Erwartet: false): " + container.equals(identicalContainer)); 
//        
//        
//        // 7. clear-Methode testen (testet Default-Implementierung von clear())
//        
//        System.out.println("\n[7. clear() Test (Default-Impl)]");
//        
//        container.clear();
//        
//        System.out.println("Größe nach clear: " + container.size()); 
//        
//        System.out.println("Ist leer: " + container.isEmpty()); 
//        
//        System.out.println("toString nach clear:\n" + container.toString());
//        
//        
//        System.out.println(">>> ENDE TESTLAUF: " + container.getClass().getSimpleName() + " <<<\n");
//        
//        System.out.println("==============================================\n");
//        
//    }
//
//    /**
//     * Main-Methode, die die Testmethode mit allen Containern aufruft (Aufgabe 3.c, 4.b, 5.b).
//     */
//    public static void main(String[] args) {
//        
//        // 1. Test des DummyContainers (testet Default-Methoden) [cite: 229]
//    	
//        Container dummy = new DummyContainer();
//        
//        performContainerTests(dummy);
//        
//        
//        // 2. Test des Vectors [cite: 247]
//        
//        Container vector = new Vector();
//        
//        performContainerTests(vector);
//        
//        
//        // 3. Test der DoubleLinkedList [cite: 255, 256]
//        
//        Container list = new DoubleLinkedList();
//        
//        performContainerTests(list);
//        
//    }
////	public static void main(String[] args) {
////		
////		Container dummy = new DummyContainer();
////		
////		Conta(dummy);
////	}
//	
		
    System.out.println(c.isEmpty());

    c.add("A");
    
    c.add("B");
    

    System.out.println(c.size());
    
    System.out.println(c.contains("A"));
    
    System.out.println(c);
    

    c.remove("A");
    
    System.out.println(c);
    

    c.clear();
    
    System.out.println(c.isEmpty());
    
}

		public static void main(String[] args) {
			
		    test(new DummyContainer());
		    
		    test(new Vector());
		    
		    test(new DoubleLinkedList());
		    
		}
		
		
		
}

	
		
		
		
