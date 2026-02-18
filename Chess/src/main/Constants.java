package main;

import java.awt.Color;

public class Constants {
	public final static boolean DEBUG_MODE = true;
	public final static boolean INVERT_BOARD = true;
	
	public final static Color LIGHT_BOARD_COLOR = Color.decode("#c8a2c8");
	public final static Color DARK_BOARD_COLOR = Color.BLACK;
	
	public final static Color BEFORE_HIGHLIGHT = Color.decode("#0ECC00");
	public final static Color AFTER_HIGHLIGHT = Color.decode("#11F200");
	public final static Color HIGHLIGHT = Color.decode("#EEF51D");
	
	public final static int BUTTON_BOARD_SIZE = 64;
	public final static int WINDOW_WIDTH = Constants.BUTTON_BOARD_SIZE * 8 + 64;
	public final static int WINDOW_HEIGHT = Constants.BUTTON_BOARD_SIZE * 8 + 100 + 32;
	
	public final static int BUTTON_WIDTH = 100;
	public final static int BUTTON_HEIGHT = 50;
}
