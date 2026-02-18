package pieces;

import movement.MoveType;
import movement.Position;

public class Queen extends Piece {

	public Queen() {
		this.type = PieceType.QUEEN;
		
		this.imagePath = "resources/pieces/queen.png";
	}
	
	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		if((dx == 0 || dy == 0) || (Math.abs(dx) == Math.abs(dy))) return MoveType.NORMAL;
		
		return MoveType.IMPOSSIBLE;
	}

}
