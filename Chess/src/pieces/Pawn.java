package pieces;

import java.util.Random;

import movement.MoveType;
import movement.Position;

public class Pawn extends Piece {
	
	public Pawn() {
		this.type = PieceType.PAWN;
		
		this.imagePath = "resources/pieces/pawn.png";
	}
	
	public MoveType getTypeOfMove(Position positionTo) {
		int dy = positionTo.getRow() - this.pos.getRow();
		int dx = positionTo.getColumn() - this.pos.getColumn();
		
		int sign = this.color == TeamColor.WHITE ? -1 : 1;
		
		// Simple Move - Just one square up
		if(
			dy == sign && 
			dx == 0
		) 
		{
			return MoveType.NORMAL;
		}
		
		// First move - two square up
		if(
			dy == 2 * sign && 
			dx == 0 &&
			!this.hasMoved
		)
		{
			return MoveType.NORMAL;
		}
		
		// Attack
		if(
			Math.abs(dx) == 1 && dy == sign
		)
		{
			return MoveType.ATTACKING;
		}
		
		return MoveType.IMPOSSIBLE;
	}
	
	public boolean isPromoting() {
		int row = this.color == TeamColor.WHITE ? 0 : 7;
		
		return this.pos.getRow() == row;
	}
	
	public Piece randomPromotion() {
		PieceType[] pieces = {PieceType.QUEEN, PieceType.ROOK, PieceType.BISHOP, PieceType.KNIGHT};
		
		Random random = new Random();
		
		int randomNum = random.nextInt(pieces.length);
		
		return this.promote(pieces[randomNum]);
	}
	
	public Piece promote() {
		return this.randomPromotion();
	}
	
	public Piece promote(PieceType pieceType) {
		Piece piece = new Queen();
		
		if(pieceType == PieceType.QUEEN) {
			piece = new Queen();
		}
		
		if(pieceType == PieceType.ROOK) {
			piece = new Rook();
		}
		
		if(pieceType == PieceType.BISHOP) {
			piece = new Bishop();
		}
		
		if(pieceType == PieceType.KNIGHT) {
			piece = new Knight();
		}
		
		piece.pos = this.pos;
		piece.color = this.color;
		piece.loadImage();
		
		return piece;
	}
	
	public boolean isAttacking(Position positionFrom, Position positionTo) {
		int dy = this.pos.getRow() - positionTo.getRow();
		int dx = this.pos.getColumn() - positionTo.getColumn();
		
		int sign = this.color == TeamColor.WHITE ? -1 : 1;
		
		return (Math.abs(dx) == 1 && this.pos.getRow() + dy * sign == positionTo.getRow());
	}
}
