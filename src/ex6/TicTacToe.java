package ex6;

public class TicTacToe {
	private static final char EMPTY = '-';
	private static final int BOARD_SIZE = 9;
	private static final int NO_MOVE = -1;
	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
			{ 0, 4, 8 }, { 2, 4, 6 }
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		this(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		int bestMove = findBestMove(player);
		if (bestMove != NO_MOVE) {
			return bestMove;
		}
		return findFirstEmptyPosition();
	}

	public TicTacToe move(int position, char player) {
		return new TicTacToe(board.toString(), position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char lineWinner = getLineWinner(line[0], line[1], line[2]);
			if (lineWinner != EMPTY) {
				return lineWinner;
			}
		}
		return EMPTY;
	}

	private int findBestMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i) && move(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstEmptyPosition() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i)) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}

	private char getLineWinner(int first, int second, int third) {
		char mark = board.charAt(first);
		if (mark != EMPTY
				&& board.charAt(second) == mark
				&& board.charAt(third) == mark) {
			return mark;
		}
		return EMPTY;
	}
}