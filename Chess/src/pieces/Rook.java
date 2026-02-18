package pieces;

import movement.MoveType;
import movement.Position;

public class Rook extends Piece {
	
	public Rook() {
		this.type = PieceType.ROOK;
		
		this.imagePath = "resources/pieces/rook.png";
	}

	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		if(dx == 0 || dy == 0) return MoveType.NORMAL;
		
		return MoveType.IMPOSSIBLE;
	}

}
