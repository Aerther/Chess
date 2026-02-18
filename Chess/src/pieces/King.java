package pieces;

import movement.MoveType;
import movement.Position;

public class King extends Piece {
	public boolean inCheck = false;
	
	public King() {
		this.type = PieceType.KING;
		
		this.imagePath = "resources/pieces/king.png";
	}
	
	public Position[] possibleMoves() {
		Position[] positions = new Position[8];
		
		int row = this.pos.getRow();
		int col = this.pos.getColumn();
		
		positions[0] = new Position(row - 1, col - 1);
		positions[1] = new Position(row, col - 1);
		positions[2] = new Position(row + 1, col - 1);
		positions[3] = new Position(row + 1, col);
		positions[4] = new Position(row + 1, col + 1);
		positions[5] = new Position(row, col + 1);
		positions[6] = new Position(row - 1, col + 1);
		positions[7] = new Position(row - 1, col);
		
		return positions;
	}

	public MoveType getTypeOfMove(Position positionTo) {
		int dx = this.pos.getColumn() - positionTo.getColumn();
		int dy = this.pos.getRow() - positionTo.getRow();
		
		if(Math.abs(dx) <= 1 && Math.abs(dy) <= 1) {
			return MoveType.NORMAL;
		}
		
		if(Math.abs(dx) == 2 && dy == 0) {
			return MoveType.CASTLE;
		}
		
		return MoveType.IMPOSSIBLE;
	}
}
