package main;

import java.awt.Image;
import java.util.ArrayList;

import movement.MoveType;
import movement.Position;
import pieces.Bishop;
import pieces.King;
import pieces.Knight;
import pieces.Pawn;
import pieces.Piece;
import pieces.PieceType;
import pieces.TeamColor;
import tools.ArrayTools;
import pieces.Queen;
import pieces.Queenight;
import pieces.Rook;

public class Board {
	
	public Piece[][] board = new Piece[8][8];
	public Piece[] whitePieces = new Piece[16];
	public Piece[] blackPieces = new Piece[16];
	
	public King whiteKing;
	public King blackKing;
	public Piece pieceMoving;
	public Piece lastPieceMoving;
	
	public TeamColor[] teams = {TeamColor.WHITE, TeamColor.BLACK};
	public int turn = 0;
	
	public Board() {
		PieceType[] order = {
			PieceType.ROOK, 
			PieceType.KNIGHT, 
			PieceType.BISHOP, 
			PieceType.QUEEN, 
			PieceType.KING, 
			PieceType.BISHOP,
			PieceType.KNIGHT,
			PieceType.ROOK
		};
		
		for(int i = 0; i < order.length; i++) {
			board[0][i] = this.createPiece(order[i]);
			board[0][i].setBlack();
			board[0][i].pos = new Position(0, i);
			board[0][i].setOriginalPosition();
			blackPieces[i] = board[0][i];
			
			board[7][i] = this.createPiece(order[i]);
			board[7][i].pos = new Position(7, i);
			board[7][i].setOriginalPosition();
			whitePieces[i] = board[7][i];
			
			if(order[i] == PieceType.KING) {
				this.whiteKing = (King) board[7][i];
				this.blackKing = (King) board[0][i];
			}
			
			board[1][i] = this.createPiece(PieceType.PAWN);
			board[1][i].setBlack();
			board[1][i].pos = new Position(1, i);
			board[1][i].setOriginalPosition();
			blackPieces[i + blackPieces.length/2] = board[1][i];
			
			board[6][i] = this.createPiece(PieceType.PAWN);
			board[6][i].pos = new Position(6, i);
			board[6][i].setOriginalPosition();
			whitePieces[i + whitePieces.length/2] = board[6][i];
		}
	}
	
	public Piece createPiece(PieceType pieceType) {
		return pieceType.createTypePiece();
	}
	
	public void display() {
		for(int row = 0; row < board.length; row++) {
			for(int col = 0; col < board[row].length; col++) {
				Piece piece = board[row][col];
				
				String name = piece == null ? "" : piece.getName();
				
				System.out.print(row + " - " + col + ": " + name + " ");
			}
			
			System.out.println();
		}
	}
	
	public boolean samePieceAtPosition(Piece piece) {
		Position pos = piece.pos;
		
		int row = pos.getRow();
		int col = pos.getColumn();
		
		if(this.isEmpty(pos)) return false;
		
		return piece.equals(board[row][col]);
	}
	
	public boolean leftKingInCheck(Position positionFrom, Position positionTo, Piece pieceMoving) {
		Piece[] piecesToCheck = teams[turn] == TeamColor.WHITE ? this.blackPieces : this.whitePieces;
		King king = teams[turn] == TeamColor.WHITE ? this.whiteKing : this.blackKing;
		
		System.out.println("Starting method leftKingInCheck");
		
		for(Piece piece : piecesToCheck) {
			Position positionStart = piece.equals(pieceMoving) ? positionTo : piece.pos;
			Position positionEnd = pieceMoving.type == PieceType.KING ? positionTo : king.pos;
			
			MoveType move = piece.getTypeOfMove(positionEnd);
			
			if(move == MoveType.IMPOSSIBLE) continue;
			
			if(Constants.DEBUG_MODE) {
				System.out.println("---------------------------");
				System.out.println("Piece: " + piece.getName());
				System.out.println("Color: " + piece.color);
				System.out.println("Captured: " + piece.captured);
				System.out.println("Move Type: " + move);
				System.out.println("Blocked: " + this.isBlocked(positionStart, positionEnd));
			}
			
			if(!this.samePieceAtPosition(piece)) continue;
			
			if(piece.captured || move == MoveType.IMPOSSIBLE || this.isBlocked(positionStart, positionEnd)) continue;
			
			if(piece.type == PieceType.PAWN && move != MoveType.ATTACKING) continue;

			System.out.println(piece.getName() + " did the check");
			piece.pos.displayReal();
			
			return true;
		}
		
		return false;
	}
	
	public boolean isBlocked(Position positionFrom, Position positionTo) {
		int dx = positionFrom.horizontalVariation(positionTo);
		int dy = positionFrom.verticalVariation(positionTo);
		
		if(dx == 0 || dy == 0) {
			if(dx == 0) {
				int max = Math.max(positionFrom.getRow(), positionTo.getRow());
				int min = Math.min(positionFrom.getRow(), positionTo.getRow());
				int col = positionFrom.getColumn();
				
				for(int i = min + 1; i <= max - 1; i++) {
					Position pos = new Position(i, col);
					
					if(!this.isEmpty(pos)) return true;
				}
			}
			
			if(dy == 0) {
				int max = Math.max(positionFrom.getColumn(), positionTo.getColumn());
				int min = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				int row = positionFrom.getRow();
				
				for(int i = min + 1; i <= max - 1; i++) {
					Position pos = new Position(row, i);
					
					if(!this.isEmpty(pos)) return true;
				}
			}
			
		} else if(Math.abs(dx) == Math.abs(dy)) {
			
			// UP
			if((dx < 0 && dy > 0) || (dx > 0 && dy < 0)) {
				int row = Math.max(positionFrom.getRow(), positionTo.getRow());
				int col = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				
				dx = Math.abs(dx);
				
				for(int i = 1; i < dx; i++) {
					Position pos = new Position(row - i, col + i);
					
					if(!this.isEmpty(pos)) return true;
				}
			} 
			
			// DOWN
			else if((dx > 0 && dy > 0) || (dx < 0 && dy < 0)) {
				int row = Math.min(positionFrom.getRow(), positionTo.getRow());
				int col = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				
				dx = Math.abs(dx);
				
				for(int i = 1; i < dx; i++) {
					Position pos = new Position(row + i, col + i);
					
					if(!this.isEmpty(pos)) return true;
				}
			}
		}
		
		return false;
	}
	
	public boolean sameColor(Position pos1, Position pos2) {
		int row1 = pos1.getRow();
		int col1 = pos1.getColumn();
		
		int row2 = pos2.getRow();
		int col2 = pos2.getColumn();
		
		if(this.isEmpty(pos1) || this.isEmpty(pos2)) return false;
		
		return board[row1][col1].color == board[row2][col2].color;
	}
	
	public void updateTurn() {
		this.turn = (this.turn + 1) % this.teams.length;
	}
	
	public boolean didACheck() {	
		Piece[] piecesToCheck = teams[turn] == TeamColor.WHITE ? this.whitePieces : this.blackPieces;
		King king = teams[turn] == TeamColor.WHITE ? this.blackKing : this.whiteKing;
		
		for(Piece piece : piecesToCheck) {
			if(piece.captured) continue;
			
			MoveType move = piece.getTypeOfMove(king.pos);
			
			if(!this.samePieceAtPosition(piece)) continue;
			
			if(move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, king.pos)) continue;
			
			if(piece.type == PieceType.PAWN && move != MoveType.ATTACKING) continue;
			
			System.out.println(king.color.getName() + " king checked by " + piece.getName());
			piece.pos.displayReal();
				
			king.inCheck = true;
				
			return true;
		}
		
		return false;
	}
	
	public void resetKingsInCheck() {
		this.whiteKing.inCheck = false;
		this.blackKing.inCheck = false;
	}
	
	public void changePieceInArray(Piece oldPiece, Piece newPiece) {
		Piece[] arrayToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.whitePieces : this.blackPieces;
		
		for(int i = 0; i < arrayToCheck.length; i++) {
			Piece piece = arrayToCheck[i];
			
			if(piece.equals(oldPiece)) {
				arrayToCheck[i] = newPiece;
				
				break;
			}
		}
	}
	
	public Piece findClosestPiece(Position positionFrom, Position positionTo, PieceType pieceToFind) {
		Piece[] piecesToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.whitePieces : this.blackPieces;
		
		Piece closestPiece = null;
		double closestDistance = Double.POSITIVE_INFINITY;
		
		for(Piece piece : piecesToCheck) {
			if(piece.type != pieceToFind || piece.captured) continue;
			
			double distance = this.getMovesBetwin(piece.pos, positionTo).size();
			
			if(distance < closestDistance) {
				closestDistance = distance;
				closestPiece = piece;
			}
		}
		
		return closestPiece;
	}
	
	public boolean makeMove(Position positionFrom, Position positionTo) {
		int fRow = positionFrom.getRow();
		int fCol = positionFrom.getColumn();
		
		int tRow = positionTo.getRow();
		int tCol = positionTo.getColumn();
		
		Piece fPiece = board[fRow][fCol];
		Piece tPiece = board[tRow][tCol];
		
		this.lastPieceMoving = this.pieceMoving;
		this.pieceMoving = fPiece;
		
		if(fPiece.color != teams[turn]) {
			System.out.println("You are trying to move the piece from the other guy");
			
			return false;
		}
		
		if(this.isBlocked(positionFrom, positionTo) && !fPiece.canJump) {
			System.out.println("Between the choosen positions there are pieces");
			
			return false;
		}
		
		MoveType move = fPiece.getTypeOfMove(positionTo);
		
		if(move == MoveType.IMPOSSIBLE) {
			System.out.println("The move with " + fPiece.getName() + " is impossible");
			
			return false;
		}
		
		if(tPiece != null) {
			if(fPiece.color == tPiece.color) {
				System.out.println("You are taking your own piece");
				
				return false;
			}
		}
		
		if(fPiece.type == PieceType.PAWN && move == MoveType.ATTACKING && this.isEmpty(positionTo)) {
			System.out.println("Changed move to en passant");
			
			move = MoveType.EN_PASSANT;
		}
		
		System.out.println("Move Type: " + move);
		
		if(move == MoveType.NORMAL && this.isEmpty(positionTo)) {
			board[fRow][fCol] = null;
			board[tRow][tCol] = fPiece;
		} else if(move == MoveType.ATTACKING || !this.isEmpty(positionTo)) {
			board[fRow][fCol] = null;
			board[tRow][tCol] = fPiece;
		} else if(move == MoveType.CASTLE) {
			Piece piece = this.findClosestPiece(positionFrom, positionTo, PieceType.ROOK);
			
			if(piece == null) return false;
			if(this.isBlocked(piece.pos, positionTo) || piece.captured || fPiece.hasMoved || piece.hasMoved) return false;
			
			ArrayList<Position> positions = this.getMovesBetwin(positionFrom, positionTo);
			positions.add(positionTo);
			
			if(this.isAttacked(positions)) return false;
			
			this.removeFromPosition(piece.pos);
			
			int colCastle = tCol - 1;
			if(piece.pos.horizontalVariation(positionTo) > 0) {
				colCastle = tCol + 1;
			}
			
			piece.move(new Position(tRow, colCastle));
			
			board[fRow][fCol] = null;
			board[tRow][tCol] = fPiece;
			board[tRow][colCastle] = piece;
		} else if(move == MoveType.EN_PASSANT) {
			Position positionTaken = this.getPositionPawnEnPassant(positionFrom, positionTo);
			
			Piece pieceTaken = this.getPiece(positionTaken);
			
			if(this.isEmpty(positionTaken) || pieceTaken == null || (fRow == 2 || fRow == 5)) {
				System.out.println("No piece to take in the en passant");
				
				return false;
			}
			
			if(pieceTaken.type != PieceType.PAWN || pieceTaken.timesUsed != 1) return false;
			if(this.lastPieceMoving == null) return false;
			
			if(!this.lastPieceMoving.equals(pieceTaken)) return false;
			
			board[fRow][fCol] = null;
			board[tRow][tCol] = fPiece;
			
			tRow = positionTaken.getRow();
			tCol = positionTaken.getColumn();
			tPiece = pieceTaken;
			
			board[tRow][tCol] = null;
		} else {
			System.out.println("This move does not exist, yet");
			
			return false;
		}
	
		if(this.leftKingInCheck(positionFrom, positionTo, fPiece)) {
			System.out.println(teams[turn].getName() + " king left in check");
			
			board[fRow][fCol] = fPiece;
			board[tRow][tCol] = tPiece;
			
			return false;
		}
		
		fPiece.move(positionTo);
		
		// Promotion
		if(fPiece.type == PieceType.PAWN) {
			Pawn pawn = (Pawn) fPiece;
			
			if(pawn.isPromoting()) {
				Piece piece = pawn.promote();
				
				board[tRow][tCol] = piece;
				
				this.changePieceInArray(pawn, piece);
			}
		}

		if(tPiece != null) {
			System.out.println(fPiece.getName() + " captured the " + tPiece.getName());
			
			tPiece.captured = true;
		}
		
		this.resetKingsInCheck();
		
		this.didACheck();
		
		return true;
	}
	
	public Position getPositionPawnEnPassant(Position positionFrom, Position positionTo) {
		int rowEnPassant = positionFrom.getRow();
		int fCol = positionFrom.getColumn();
		
		int colEnPassant = fCol - 1;
		
		if(positionFrom.horizontalVariation(positionTo) > 0) {
			colEnPassant = fCol + 1;
		}
		
		return new Position(rowEnPassant, colEnPassant);
	}
	
	public boolean isAttacked(ArrayList<Position> positions) {
		Piece[] piecesToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.blackPieces : this.whitePieces;
		
		for(Piece piece : piecesToCheck) {
			if(piece.captured) continue;
			
			for(Position position : positions) {
				MoveType move = piece.getTypeOfMove(position);
				
				if(!this.samePieceAtPosition(piece)) continue; 
				
				if(move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, position)) continue;
				
				if(piece.type == PieceType.PAWN && move != MoveType.ATTACKING) continue;
				
				return true;
			}
		}
		
		return false;
	}
	
	public boolean isAttacked(Position position) {
		Piece[] piecesToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.blackPieces : this.whitePieces;
		
		for(Piece piece : piecesToCheck) {
			if(piece.captured) continue;
			
			MoveType move = piece.getTypeOfMove(position);
				
			if(!this.samePieceAtPosition(piece)) continue; 
				
			if(move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, position)) continue;
				
			if(piece.type == PieceType.PAWN && move != MoveType.ATTACKING) continue;
				
			return true;
		}
		
		return false;
	}
	
	public boolean isThisType(Position position, PieceType pieceType) {
		int row = position.getRow();
		int col = position.getColumn();
		
		if(this.isEmpty(position)) return false;
		
		return board[row][col].type == pieceType;
	}
	
	public void removeFromPosition(Position position) {
		int row = position.getRow();
		int col = position.getColumn();
		
		board[row][col] = null;
	}
	
	public TeamColor getTeamTurn() {
		return this.teams[this.turn];
	}
	
	public boolean isCheckMate(Position positionFrom, Position positionTo) {
		// can capture
		// can block
		// king moves
		
		Piece[] piecesToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.whitePieces : this.blackPieces;
		King king = this.getTeamTurn() == TeamColor.WHITE ? this.whiteKing : this.blackKing;
		
		if(!king.inCheck) {
			System.out.println("King is not in check");
			
			return false;
		}
		
		// Capture
		for(Piece piece : piecesToCheck) {
			MoveType move = piece.getTypeOfMove(positionTo);
			
			if(move == MoveType.IMPOSSIBLE) continue;
			
			System.out.println("---------------------------------------");
			System.out.println("Piece: " + piece.type);
			System.out.println("Piece captured: " + piece.captured);
			System.out.println("Move Type: " + move);
			System.out.println("Blocked: " + this.isBlocked(piece.pos, positionTo));
			System.out.println("Left King in check: " + this.leftKingInCheck(piece.pos, positionTo, piece));
			System.out.println();
			
			if(piece.captured || move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, positionTo) || this.leftKingInCheck(piece.pos, positionTo, piece)) continue;
			
			if(piece.type == PieceType.PAWN && move != MoveType.ATTACKING) continue;
			
			System.out.println("Attacking piece can be captured by " + piece.getName());
			
			return false;
		}
		
		// Blocking
		ArrayList<Position> positions = this.getMovesBetwin(king.pos, positionTo);
		
		for(Piece piece : piecesToCheck) {
			if(piece.captured) continue;
			
			for(Position position : positions) {
				MoveType move = piece.getTypeOfMove(position);
				
				if(move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, position) || this.leftKingInCheck(piece.pos, position, piece)) continue;
				
				if(piece.type == PieceType.PAWN && move == MoveType.ATTACKING) continue;
				
				System.out.println("Can block the check by " + piece.getName());
				
				return false;
			}
		}
		
		piecesToCheck = this.getTeamTurn() == TeamColor.WHITE ? this.blackPieces : this.whitePieces;
		
		// King moves
		Position[] kingMoves = king.possibleMoves();
		for(Piece piece : piecesToCheck) {
			if(piece.captured) continue;
			
			for(int i = 0; i < kingMoves.length; i++) {
				Position position = kingMoves[i];
				
				if(position == null) continue;
				
				MoveType move = piece.getTypeOfMove(position);
				
				if((move == MoveType.IMPOSSIBLE || this.isBlocked(piece.pos, position)) && this.isEmpty(position)) continue;
				
				kingMoves[i] = null;
			}
		}
		
		if(ArrayTools.countNonNulls(kingMoves) != 0) {
			System.out.println("King still has valid moves");
			
			System.out.println("Positions valid");
			for(Position position : kingMoves) {
				if(position == null) continue;
				
				position.displayReal();
			}
			
			return false;
		}
		
		return true;
	}
	
	public boolean isEmpty(Position position) {
		int row = position.getRow();
		int col = position.getColumn();
		
		return board[row][col] == null;
	}
	
	public String getPieceName(Position position) {
		int row = position.getRow();
		int col = position.getColumn();
		
		if(board[row][col] == null) return "";
		
		return board[row][col].getName();
	}
	
	public TeamColor getPieceColor(Position position) {
		int row = position.getRow();
		int col = position.getColumn();
		
		if(board[row][col] == null) return TeamColor.NONE;
		
		return board[row][col].color;
	}
	
	public Image getPieceImage(Position position) {
		Piece piece = this.getPiece(position);
		
		return piece.image;
	}
	
	public Piece getPiece(Position position) {
		int row = position.getRow();
		int col = position.getColumn();
		
		return this.board[row][col];
	}
	
	public ArrayList<Position> getMovesBetwin(Position positionFrom, Position positionTo) {
		ArrayList<Position> positions = new ArrayList<>();
		
		int dx = positionFrom.horizontalVariation(positionTo);
		int dy = positionFrom.verticalVariation(positionTo);
		
		if(dx == 0 || dy == 0) {
			if(dx == 0) {
				int max = Math.max(positionFrom.getRow(), positionTo.getRow());
				int min = Math.min(positionFrom.getRow(), positionTo.getRow());
				int col = positionFrom.getColumn();
				
				for(int i = min + 1; i <= max - 1; i++) {
					Position pos = new Position(i, col);
					
					if(this.isEmpty(pos)) {
						positions.add(pos);
					}
				}
			}
			
			if(dy == 0) {
				int max = Math.max(positionFrom.getColumn(), positionTo.getColumn());
				int min = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				int row = positionFrom.getRow();
				
				for(int i = min + 1; i <= max - 1; i++) {
					Position pos = new Position(row, i);
					
					if(this.isEmpty(pos)) {
						positions.add(pos);
					}
				}
			}
			
		} else if(Math.abs(dx) == Math.abs(dy)) {
			
			// UP
			if((dx < 0 && dy > 0) || (dx > 0 && dy < 0)) {
				int row = Math.max(positionFrom.getRow(), positionTo.getRow());
				int col = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				
				dx = Math.abs(dx);
				
				for(int i = 1; i < dx; i++) {
					Position pos = new Position(row - i, col + i);
					
					if(this.isEmpty(pos)) {
						positions.add(pos);
					}
				}
			} 
			
			// DOWN
			else if((dx > 0 && dy > 0) || (dx < 0 && dy < 0)) {
				int row = Math.min(positionFrom.getRow(), positionTo.getRow());
				int col = Math.min(positionFrom.getColumn(), positionTo.getColumn());
				
				dx = Math.abs(dx);
				
				for(int i = 1; i < dx; i++) {
					Position pos = new Position(row + i, col + i);
					
					if(this.isEmpty(pos)) {
						positions.add(pos);
					}
				}
			}
		}
		
		return positions;
	}
}
