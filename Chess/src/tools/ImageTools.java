package tools;

import java.awt.Color;
import java.awt.image.BufferedImage;

import pieces.PieceType;
import pieces.TeamColor;

public class ImageTools {
	public static Color borderColor;
	public static Color fillColor;
	
	public static void loadColor(TeamColor teamColor) {
		if(teamColor == TeamColor.WHITE) {
			borderColor = Color.BLACK;
			fillColor = Color.WHITE;
		} else if(teamColor == TeamColor.BLACK) {
			borderColor = Color.WHITE;
			fillColor = Color.BLACK;
		}
	}
	
	public static BufferedImage transformColor(BufferedImage image, TeamColor teamColor) {
		loadColor(teamColor);
		
		int width = image.getWidth();
		int height = image.getHeight();
		
		BufferedImage newImage = new BufferedImage(width, height, image.getType());
		
		for(int x=0; x < width; x++) {
			for(int y=0; y < height; y++) {
				int pixel = image.getRGB(x, y);
				
				int red = (pixel >> 16) & 0xff;
				int green = (pixel >> 8) & 0xff;
				int blue = (pixel) & 0xff;
				
				if(isTransparent(red, green, blue)) continue;
				
				Color useColor = fillColor;
				
				if(isBlack(red, green, blue)) {
					useColor = borderColor;
				} else if(isWhite(red, green, blue)) {
					useColor = fillColor;
				}

				newImage.setRGB(x, y, useColor.getRGB());
			}
		}

		return newImage;
	}
	
	public static boolean isBlack(int red, int green, int blue) {
		return (red == 0 && green == 0 && blue == 0);
	}
	
	public static boolean isWhite(int red, int green, int blue) {
		return (red == 255 && green == 255 && blue == 255);
	}
	
	public static boolean isTransparent(int red, int green, int blue) {
		return (red == 255 && green == 0 && blue == 0);
	}
}
