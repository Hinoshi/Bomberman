package de.tha.prog2.praktikum.game.gameobjects;

import de.tha.prog2.praktikum.game.util.XY;

public interface GameObject {

	XY getLocation();
	
	public void updatePoints(int delta);
	
	public int getID();
	
	public int getPoints();
	
	public void nextStep();
}
