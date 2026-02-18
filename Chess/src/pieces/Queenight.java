package pieces;

import movement.MoveType;
import movement.Position;

public class Queenight extends Piece {

	public Queenight() {
		this.type = PieceType.QUEENIGHT;
		this.canJump = true;
		
		this.imagePath = "resources/pieces/queen_violeta.jpg";
	}

	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		if((dx == 0 || dy == 0) || (Math.abs(dx) == Math.abs(dy))) return MoveType.NORMAL;
		
		dx = Math.abs(dx);
		dy = Math.abs(dy);
		
		if((dx == 2 && dy == 1) || (dx == 1 && dy == 2)) return MoveType.NORMAL;
		
		return MoveType.IMPOSSIBLE;
	}
}
