package pieces;

public enum PieceType {
	KING {
		public int getValue() {
			return 1;
		}
		
		public String getName() {
			return "king";
		}
		
		public Piece createTypePiece() {
			return new King();
		}
	}, 
	
	QUEEN {
		public int getValue() {
			return 9;
		}
		
		public String getName() {
			return "queen";
		}
		
		public Piece createTypePiece() {
			return new Queen();
		}
	}, 
	
	PAWN {
		public int getValue() {
			return 1;
		}
		
		public String getName() {
			return "pawn";
		}
		
		public Piece createTypePiece() {
			return new Pawn();
		}
	}, 
	
	BISHOP {
		public int getValue() {
			return 3;
		}
		
		public String getName() {
			return "bishop";
		}
		
		public Piece createTypePiece() {
			return new Bishop();
		}
	}, 
	
	KNIGHT {
		public int getValue() {
			return 3;
		}
		
		public String getName() {
			return "knight";
		}
		
		public Piece createTypePiece() {
			return new Knight();
		}
	},
	
	ROOK {
		public int getValue() {
			return 5;
		}
		
		public String getName() {
			return "rook";
		}
		
		public Piece createTypePiece() {
			return new Rook();
		}
	},
	
	QUEENIGHT {
		public int getValue() {
			return 12;
		}
		
		public String getName() {
			return "queenight";
		}

		public Piece createTypePiece() {
			return new Queenight();
		}
	};
	
	public abstract int getValue();
	public abstract String getName();
	public abstract Piece createTypePiece();
}
