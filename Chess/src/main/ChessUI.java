package main;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

import movement.Position;
import pieces.Bishop;
import pieces.King;
import pieces.Knight;
import pieces.Pawn;
import pieces.Piece;
import pieces.TeamColor;
import pieces.Queen;
import pieces.Rook;

public class ChessUI extends JFrame implements ActionListener {
	
	public Board board = new Board();
	public JButton buttonSelected;
	public JButton[][] buttons = new JButton[8][8];
	
	public ChessUI() {
		super();
		
		this.setTitle("Chess");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
		
		this.getContentPane().setLayout(null);
	    this.getContentPane().setBackground(Color.BLACK);
	    this.getContentPane().setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));

	    this.createComponents();

	    this.pack();
	    this.setLocationRelativeTo(null);
	    this.setResizable(false);
	}
	
	public void createComponents() {
		this.getContentPane().removeAll();
		
		for(int row = 0; row < 8; row++) {
			JButton[] buttonsRow = new JButton[8];
			
			for(int col = 0; col < 8; col++) {
				JButton button = new JButton("");
				
				Color background = Math.abs(row - col) % 2 == 0 ? Constants.LIGHT_BOARD_COLOR : Constants.DARK_BOARD_COLOR;
				Color foreground = background == Constants.LIGHT_BOARD_COLOR ? Constants.DARK_BOARD_COLOR : Constants.LIGHT_BOARD_COLOR;
				
				button.setBackground(background);
				button.setForeground(foreground);
				
				button.setBounds(
					col * Constants.BUTTON_BOARD_SIZE + 32, 
					row * Constants.BUTTON_BOARD_SIZE + 100, 
					Constants.BUTTON_BOARD_SIZE, 
					Constants.BUTTON_BOARD_SIZE
				);
				button.addActionListener(this);
				
				button.putClientProperty("position", new Position(row, col));
				
				this.getContentPane().add(button);
				
				buttonsRow[col] = button;
			}
			
			this.buttons[row] = buttonsRow;
		}
		
		JButton button = new JButton("Restart");
		button.setBackground(Constants.LIGHT_BOARD_COLOR);
		button.setForeground(Constants.DARK_BOARD_COLOR);
		button.setBounds(
			Constants.WINDOW_WIDTH/3 - Constants.BUTTON_WIDTH/2, 
			132/3 - Constants.BUTTON_HEIGHT/2,
			Constants.BUTTON_WIDTH, 
			Constants.BUTTON_HEIGHT
		);
		
		//this.getContentPane().add(button);
		
		this.getContentPane().validate();
		this.getContentPane().repaint();
		
		this.startBoard();
	}
	
	public void startBoard() {
		this.removeButtons();
		
		for(int row = 0; row < this.buttons.length; row++) {
			for(int col = 0; col < this.buttons[row].length; col++) {
				JButton button = this.buttons[row][col];
				
				Position pos = (Position) button.getClientProperty("position");
				
				Piece piece = this.board.getPiece(pos);
				
				button.setIcon(null);
			
				this.getContentPane().add(button);
				
				if(piece == null) continue;
				
				piece.loadImage();

				button.setIcon(new ImageIcon(piece.image));
			}
		}
		
		this.getContentPane().revalidate();
		this.getContentPane().repaint();
	}
	
	public void invertButtons() {
		JButton[][] newButtons = new JButton[8][8];
			
		int nRow = 0;
		int nCol = 0;
			
		for(int row = this.buttons.length - 1; row >= 0; row--) {
			JButton[] buttons = new JButton[8];
				
			nCol = 0;
				
			for(int col = this.buttons[row].length - 1; col >= 0; col--) {
				JButton button = this.buttons[row][col];
				button.putClientProperty("position", new Position(nRow, nCol));
					
				buttons[nCol] = button;
				nCol++;
			}
				
			newButtons[nRow] = buttons;
			nRow++;
		}
		
		this.buttons = newButtons;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		JButton button = (JButton) e.getSource();
		Position position = (Position) button.getClientProperty("position");
		
		if(this.buttonSelected == null) {
			if(board.isEmpty(position)) return;
			
			if(board.getPieceColor(position) != board.getTeamTurn()) return;
			
			button.setBackground(Constants.HIGHLIGHT);
			this.buttonSelected = button;
			return;
		}
		
		Position positionFrom = (Position) this.buttonSelected.getClientProperty("position");
		
		if(!board.isEmpty(position) && board.sameColor(position, positionFrom)) {
			System.out.println("Changed the choosen piece - CHESSUI");
			
			this.setButtonBackground(this.buttonSelected, positionFrom);
			this.setButtonsBackground();
			button.setBackground(Constants.HIGHLIGHT);
			
			this.buttonSelected = button;
			return;
		}
		
		if(!board.makeMove(positionFrom, position)) {
			System.out.println("The move was not possible - CHESSUI");
			
			this.setButtonBackground(this.buttonSelected, positionFrom);
			this.setButtonsBackground();
			
			this.buttonSelected = null;
			return;
		}
		
		board.updateTurn();
		
		System.out.println("Checkmate: " + board.isCheckMate(positionFrom, position));
		
		if(board.isCheckMate(positionFrom, position)) {
			this.resetBoard();
			this.createComponents();
			
			this.buttonSelected = null;
			
			return;
		}
		
		button.setIcon(new ImageIcon(board.getPieceImage(position)));
		
		this.buttonSelected.setIcon(null);
		
		this.buttonSelected = null;
		
		if(Constants.INVERT_BOARD) {
			this.invertButtons();
		}
		
		this.startBoard();

		this.setButtonsBackground(positionFrom, position);
	}
	
	public void resetBoard() {
		this.board = new Board();
	}
	
	public void setButtonsBackground(Position positionBefore, Position positionAfter) {
		Component[] comps = this.getContentPane().getComponents();
		
		for(Component comp : comps) {
			if(!(comp instanceof JButton)) continue;
			
			JButton button = (JButton) comp;
			
			Position pos = (Position) button.getClientProperty("position");
			
			this.setButtonBackground(button, pos);
			
			if(pos.isEqual(positionBefore)) {
				button.setBackground(Constants.BEFORE_HIGHLIGHT);
			}
			
			else if(pos.isEqual(positionAfter)) {
				button.setBackground(Constants.AFTER_HIGHLIGHT);
			}
			
			if(this.board.whiteKing.pos.isEqual(pos) && this.board.whiteKing.inCheck) {
				button.setBackground(Color.RED);
			}
			
			else if(this.board.blackKing.pos.isEqual(pos) && this.board.blackKing.inCheck) {
				button.setBackground(Color.RED);
			}
		}
	}
	
	public void removeButtons() {
		Component[] comps = this.getContentPane().getComponents();
		
		for(Component comp : comps) {
			if(!(comp instanceof JButton)) continue;
			
			JButton button = (JButton) comp;
			
			Position pos = (Position) button.getClientProperty("position");
			
			if(pos == null) continue;
			
			this.getContentPane().remove(comp);
		}
	}
	
	public void setButtonsBackground() {
		Component[] comps = this.getContentPane().getComponents();
		
		for(Component comp : comps) {
			if(!(comp instanceof JButton)) continue;
			
			JButton button = (JButton) comp;
			
			Position pos = (Position) button.getClientProperty("position");
			
			if(this.board.whiteKing.pos.isEqual(pos) && this.board.whiteKing.inCheck) {
				button.setBackground(Color.RED);
			}
			
			else if(this.board.blackKing.pos.isEqual(pos) && this.board.blackKing.inCheck) {
				button.setBackground(Color.RED);
			}
		}
	}
	
	public void resetButtonsBackground() {
		Component[] comps = this.getContentPane().getComponents();
		
		for(Component comp : comps) {
			if(!(comp instanceof JButton)) continue;
			
			JButton button = (JButton) comp;
			
			Position pos = (Position) button.getClientProperty("position");
			
			this.setButtonBackground(button, pos);
		}
	}
	
	public void setButtonBackground(JButton button, Position pos) {
		Color background = Math.abs(pos.getRow() - pos.getColumn()) % 2 == 0 ? Constants.LIGHT_BOARD_COLOR : Constants.DARK_BOARD_COLOR;
		Color foreground = background == Constants.LIGHT_BOARD_COLOR ? Constants.DARK_BOARD_COLOR : Constants.LIGHT_BOARD_COLOR;
		
		button.setBackground(background);
		button.setForeground(foreground);
	}
	
	public JButton findButtonByPosition(Position pos) {
		Component[] comps = this.getContentPane().getComponents();
		
		for(Component comp : comps) {
			if(!(comp instanceof JButton)) continue;
			
			var button = (JButton) comp;
			
			var position = (Position) button.getClientProperty("position");
			
			if(pos.isEqual(position)) {
				return button;
			}
		}
		
		return null;
	}
}
