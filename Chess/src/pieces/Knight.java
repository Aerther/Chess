package pieces;

import movement.MoveType;
import movement.Position;

public class Knight extends Piece {

	public Knight() {
		this.type = PieceType.KNIGHT;
		this.canJump = true;
		
		this.imagePath = "resources/pieces/knight.png";
	}

	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		dx = Math.abs(dx);
		dy = Math.abs(dy);
		
		if((dx == 2 && dy == 1) || (dx == 1 && dy == 2)) return MoveType.NORMAL;
		
		return MoveType.IMPOSSIBLE;
	}

}
