import com.sun.nio.sctp.AbstractNotificationHandler;

import java.util.Random;

public class GameServiceImpl implements Game{
    Player playerOne,playerTwo;
    Piece [][] board;
    Integer m;
    Integer n;

    public GameServiceImpl(Player playerOne, Player playerTwo, Piece[][] board, Integer m, Integer n) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.board = board;
        this.m = m;
        this.n = n;
    }
    @Override
    public void startGame() {
        boolean turn=true;
        Random random=new Random();
        String winner=new String();
        while(true) {
            Integer startX=random.nextInt(m);
            Integer startY=random.nextInt(n);
            board[startX][startY]=turn?playerOne.getPiece():playerTwo.getPiece();
            if(winner.isEmpty()) {
                for (int i = 0; i < m; i++) {
                    if (board[i][0] != null && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                        winner = turn ? playerOne.getName() : playerTwo.getName();
                        break;
                    }
                }
            }
            if(winner.isEmpty()) {
                for (int j = 0; j < n; j++) {
                    if (board[0][j] != null && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                        winner = turn ? playerOne.getName() : playerTwo.getName();
                        break;
                    }
                }
            }
            if(winner.isEmpty()) {
                if (board[0][0] != null && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
                    winner = turn ? playerOne.getName() : playerTwo.getName();
                    break;
                }
            }
            if(winner.isEmpty()) {
                if (board[0][2] != null && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
                    winner = turn ? playerOne.getName() : playerTwo.getName();
                    break;
                }
            }
            if(!winner.isEmpty()) {
                break;
            }
            turn=!turn;
        }
        System.out.println("Winner : "+winner);
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(board[i][j]!=null) {
                    System.out.print(board[i][j]+" ");
                }
                else {
                    System.out.print("-"+" ");
                }
            }
            System.out.println();
        }
    }
}
