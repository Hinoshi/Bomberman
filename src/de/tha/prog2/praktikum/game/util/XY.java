package de.tha.prog2.praktikum.game.util;

public class XY {

	private final  int  X ; 
	
	private  final int  Y ; 
	
	public XY(int X , int Y ) {
		
		this.X = X ;
		
		this.Y = Y ;
	}
	
	public int getX() {
		
		return  X;
	}
	
	public int getY() {
		
		return  Y;
	}
	
	public XY move(XY direction) {
		
		int newX = this.X + direction.getX();
		
		int newY = this.Y + direction.getY();
		
		return new  XY(newX, newY) ;
	}
	
	/**
     * Stellt sicher, dass der Punkt in einen String umgewandelt werden kann.
     */
	
	@Override
	public String toString() {
		
		return "(" +this.X + "," + this.Y +")";
	}
	
	@Override
	
	public boolean equals(Object o) {
		
		if (this==o) {
		
			return true ;
		}
		
		if (o == null|| getClass() !=o.getClass()) {
			
			return false ;
		}
		
		XY xy = (XY) o ;
		
		return X == xy.X && Y == xy.Y ;
	}
}
