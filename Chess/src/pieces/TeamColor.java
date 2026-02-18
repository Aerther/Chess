package pieces;

public enum TeamColor {
	BLACK {
		public String getName() {
			return "black";
		}
	}, 
	
	WHITE {
		public String getName() {
			return "white";
		}
	},
	
	NONE {
		public String getName() {
			return "none";
		}
	};
	
	public abstract String getName();
}
