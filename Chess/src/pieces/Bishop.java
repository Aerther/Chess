package pieces;

import movement.MoveType;
import movement.Position;

public class Bishop extends Piece {
	
	public Bishop() {
		this.type = PieceType.BISHOP;
		
		this.imagePath = "resources/pieces/bishop.png";
	}

	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		if(Math.abs(dx) == Math.abs(dy)) return MoveType.NORMAL;
		
		return MoveType.IMPOSSIBLE;
	}

}
