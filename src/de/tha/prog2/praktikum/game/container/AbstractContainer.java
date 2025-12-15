package de.tha.prog2.praktikum.game.container;

public abstract class AbstractContainer implements Container{
	
	@Override
	
	public String toString() {
		
		StringBuilder sb = new  StringBuilder();
		
		sb.append("Container content : \n ");
		
		for (int i = 0; i < size(); i++) {
			
			sb.append("Element ")
			.append(i)
			.append(" : ")
			.append(get(i) != null ? get(i).toString(): " null ")
			.append("\n");
		}
		
		
		return sb.toString() ;
		
	}
	
	@Override
	 public boolean equals(Object o) {
	
	 if (!(o instanceof Container)) {
         return false;
     }

     Container other = (Container) o;

     if (size() != other.size()) {
         return false;
     }

     for (int i = 0; i < size(); i++) {
         if (!get(i).equals(other.get(i))) {
             return false;
         }
     }

     return true;
	}
}
