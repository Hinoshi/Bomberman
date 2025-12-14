package de.tha.prog2.praktikum.game.container;

public abstract class AbstractContainer implements Container{
	
	@Override
	
	public String toString() {
		
		StringBuilder sb = new  StringBuilder();
		
		sb.append("Container conten : \n ");
		
		for (int i = 0; i < size(); i++) {
			
			sb.append("Elemet")
			.append(i)
			.append(": ")
			.append(get(i) != null ? get(i).toString(): "null")
			.append("\n");
		}
		
		
		return sb.toString() ;
		
	}
	
	@Override
	
	public boolean equals(Object o) {
		
	
		if (o == this) {
	        return true; // 1. Wenn es dasselbe Objekt ist, sind sie gleich.
	        
	    }
	    // 2. Prüfen, ob das andere Objekt überhaupt ein Container ist.
		
	    if (!(o instanceof Container)) {
	    	
	        return false;
	    }
	    
	    Container other = (Container) o; // Casten zum Container-Interface
	    
	    // 3. Zuerst Größe prüfen: Ungleiche Größe = ungleich.
	    
	    if (this.size() != other.size()) {
	    	
	        return false;
	    }
	    
	    // 4. Elementweise Prüfung (in der gleichen Reihenfolge!)
	    
	    for (int i = 0; i < size(); i++) {
	    	
	        Object thisElement = this.get(i);
	        
	        Object otherElement = other.get(i);
	        
	        
	        // Element-Gleichheit prüfen:
	        
	        if (thisElement == null) {
	        	
	            // Wenn das Element in diesem Container null ist, muss es auch im anderen null sein.
	        	
	            if (otherElement != null) return false;
	            
	        } else if (!thisElement.equals(otherElement)) {
	        	
	            // Ansonsten: Prüfe die Gleichheit der Objekte selbst (z.B. zweier Bomberman-Instanzen)
	        	
	            return false;
	            
	        }
	    }
	    
	    return true; // Alle Prüfungen bestanden.
	}
}
