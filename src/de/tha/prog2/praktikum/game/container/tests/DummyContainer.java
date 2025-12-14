package de.tha.prog2.praktikum.game.container.tests;

import de.tha.prog2.praktikum.game.container.Container;

import java.util.ArrayList;

import java.util.*
;
public class DummyContainer implements Container {
	
	private List<Object> arrayList = new ArrayList<>();
	
	@Override
	public boolean add(Object o) {
		return arrayList.add(o);
	}

	@Override
	public Object get(int i) {
		return arrayList.get(i);
	}

	@Override
	public int size() {
		return arrayList.size();
	}

	@Override
	public boolean remove(Object o) {
		return arrayList.remove(o);
	}

	
//	@Override
//    public Iterator<Object> iterator() {
//        // Muss in Blatt 4 implementiert werden. Hier kann es null zurückgeben 
//        // oder eine einfache leere Implementierung nutzen, um Compilefehler zu vermeiden,
//        // falls Sie Iterable bereits im Container Interface hinzugefügt haben.
//        return null; 
//    }

}
