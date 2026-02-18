package pieces;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import movement.MoveType;
import movement.Position;
import tools.ImageTools;

public abstract class Piece {
	public Position pos;
	public Position originalPosition;
	public PieceType type = PieceType.PAWN;
	public TeamColor color = TeamColor.WHITE;
	public boolean hasMoved = false;
	public boolean canJump = false;
	public boolean captured = false;
	public int timesUsed = 0;
	
	public Image image;
	public String imagePath;
	
	public abstract MoveType getTypeOfMove(Position positionTo);
	
	public void move(Position positionTo) {
		this.pos = positionTo;
		this.hasMoved = true;
		this.timesUsed += 1;
	}
	
	public void loadImage() {
		try {
			BufferedImage bImage = ImageIO.read(new File(this.imagePath));
			
			bImage = ImageTools.transformColor(bImage, this.color);
			
			this.image = bImage.getScaledInstance(16 * 4, 16 * 4, Image.SCALE_REPLICATE);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void setWhite() {
		this.color = TeamColor.WHITE;
	}
	
	public void setBlack() {
		this.color = TeamColor.BLACK;
	}
	
	public String getName() {
		return this.type.getName();
	}
	
	// TO DO : castle could work with this after they have moved
	public void setHasMoved() {
		this.hasMoved = !this.pos.isEqual(this.originalPosition);
	}
	
	public void setOriginalPosition(int row, int col) {
		this.originalPosition = new Position(row, col);
	}
	
	public void setOriginalPosition() {
		this.originalPosition = this.pos;
	}
	
	public void clone(Piece piece) { 
		this.hasMoved = piece.hasMoved;
		this.originalPosition = piece.originalPosition;
		this.color = piece.color;
		this.pos = piece.pos;
	}
}
