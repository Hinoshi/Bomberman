package de.tha.prog2.praktikum.game.container.tests;

import de.tha.prog2.praktikum.game.container.Container;
import java.util.ArrayList;


public class DummyContainer implements Container {
	private java.util.List<Object> arrayList = new ArrayList<>();
	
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

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean contains(Object o) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object[] toArray() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}
}
