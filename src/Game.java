import java.util.Random;
import java.util.Scanner;
class TicTacToe1{
	
	
	static char[][] board;


	public TicTacToe1() {

		board = new char[3][3];
		initate();
	}

	void initate() {

		for(int i=0;i<board.length;i++) {
			for(int j=0;j<board[i].length;j++) {
				board[i][j]=' ';
			}
		}
	}

	static void disp() {
		System.out.println("-------------");
		for(int i=0;i<board.length;i++)
		{
			System.out.print("| ");
			for(int j=0;j<board[i].length;j++) 
			{
				System.out.print( board[i][j] + " | ");
			}
			System.out.println();
			System.out.println("-------------");
		}

	}

	static void placeMark(int row , int col , char mark) {
		if(row >=0 && row<=2 && col >=0 &&col<=2) {
			board[row][col]=mark;
		}
		else {
			System.out.println("Invalid Postion");
		}
	}

	static boolean checkColWin() {

		for(int j=0;j<=2;j++) {
			if(board[0][j]!= ' ' && board[0][j]==board[1][j]&&
					board[1][j]==board[2][j]) {
				return true;
			}
		}
		return false;
	}

	static boolean checkRowWin() {
		for(int i=0;i<=2;i++) {
			if(board[i][0]!=' ' &&  board[i][0]==board[i][1]&& 
					board[i][1]==board[i][2]) {
				return true;
			}
		}
		return false;
	}

	static boolean checkDiagWin() {
		if(board[0][0] !=' ' &&    board[0][0]==board[1][1] && board[1][1]==board[2][2] ||
				board[0][2] !=' ' && board[0][2]==board[1][1] && board[1][1]==board[2][0]) {
			return true;
		}
		else {
			return false;
		}
	}

	static boolean checkDraw() {
		for(int i =0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
				if(board[i][j]==' ') {
					return false;
				}
			}
		}
		return true;
	}
}


abstract class Player {

	String name;
	char Mark;

	abstract void MakeMove();

	boolean validMove(int row , int col) {

		if( row>=0 && row<=2 &&
				col >=0 && col <=2)
		{
			if(TicTacToe1.board[row][col] == ' ') {
				return true;
			}
		}
		return false;

	}
}


class HumanPlayer extends Player{ 


	HumanPlayer(String name ,char Mark){

		this.name = name;
		this.Mark = Mark;
	}

	void MakeMove() {

		Scanner scan =new Scanner(System.in);
		int row;
		int col;
		do {
			System.out.println("Enter the Row and Col");
			row = scan.nextInt();
			col = scan.nextInt();


		} while ( ! validMove(row, col));

		TicTacToe1.placeMark(row, col, Mark);

	}
}

class AIPlayer extends Player{

	AIPlayer(String name ,char Mark){

		this.name = name;
		this.Mark = Mark;
	}

	void MakeMove() {

		Scanner scan =new Scanner(System.in);
		int row;
		int col;
		do {

			Random r =new Random();
			row = r.nextInt(3);
			col = r.nextInt(3);


		} while ( ! validMove(row, col));

		TicTacToe1.placeMark(row, col, Mark);

	}
}


public class Game {

	public static void main(String[] args) {

		TicTacToe1 t =new TicTacToe1();

		HumanPlayer p1 = new HumanPlayer("Player 1 " , 'x');
		AIPlayer  p2 =new AIPlayer("AI " , 'o');

		Player cp;

		cp = p1;

		while(true) {

			System.out.println(cp.name +"Trun");
			cp.MakeMove();
			TicTacToe1.disp();
			if(TicTacToe1.checkColWin() || TicTacToe1.checkRowWin()
					|| TicTacToe1.checkDiagWin() ) {

				System.out.println(cp.name + " Has Won ");
				break;
			}
			else if(TicTacToe1.checkDraw()) {
				System.out.println("Game is Draw");
				break;
			}

			else {
				if(cp==p1) {
					cp = p2;
				}
				else {
					cp = p1;
				}
			}

		}
	}

}
