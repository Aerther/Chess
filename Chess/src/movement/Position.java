package movement;

public class Position {
	public int[] position = new int[2];
	
	public Position(int row, int col) {
		this.position[0] = Math.min(7, Math.max(row, 0));
		this.position[1] = Math.min(7, Math.max(col, 0));
	}
	
	public Position(int[] position) {
		this.position = position;
	}
	
	public int getRow() {
		return this.position[0];
	}
	
	public int getColumn() {
		return this.position[1];
	}
	
	public int verticalVariation(Position position) {
		return position.getRow() - this.getRow();
	}
	
	public int horizontalVariation(Position position) {
		return position.getColumn() - this.getColumn();
	}
	
	public boolean isEqual(Position position) {
		return (this.getRow() == position.getRow() && this.getColumn() == position.getColumn());
	}
	
	public void display() {
		System.out.println("row: " + this.getRow());
		System.out.println("col: " + this.getColumn());
	}
	
	public void displayReal() {
		System.out.println("row: " + (this.getRow() + 1));
		System.out.println("col: " + (this.getColumn() + 1));
	}
}
