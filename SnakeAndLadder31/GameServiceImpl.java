import java.util.HashMap;
import java.util.Random;

public class GameServiceImpl implements Game{
    HashMap<Pair<Integer,Integer>,Pair<Integer,Integer>> snakes,ladders;
    Player playerOne,playerTwo;
    Integer[][] board;
    Integer m,n;
    public GameServiceImpl(HashMap<Pair<Integer, Integer>, Pair<Integer, Integer>> snakes, HashMap<Pair<Integer, Integer>, Pair<Integer, Integer>> ladders, Player playerOne, Player playerTwo, Integer[][] board, Integer m, Integer n) {
        this.snakes = snakes;
        this.ladders = ladders;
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
        Pair<Integer,Integer> currentPosition;
        while(true) {
            Integer startX=random.nextInt(m);
            Integer startY=random.nextInt(n);
            board[startX][startY]=turn? playerOne.getId() : playerTwo.getId();
            currentPosition=new Pair<>(startX,startY);
            if(turn) {
                processTurn(playerOne,currentPosition);
            }
            else if(!turn) {
                processTurn(playerTwo,currentPosition);
            }
            if(startX==(m-1) && startY==(n-1)) {
                System.out.println("Winner : "+(turn?playerOne.getName() : playerTwo.getName()));
                break;
            }
            turn=!turn;
        }
    }

    @Override
    public void processTurn(Player player,Pair<Integer,Integer>currentPosition) {
        if(!snakes.containsKey(currentPosition) && !ladders.containsKey(currentPosition)) {
            player.setCurrentPosition(currentPosition);
            return ;
        }
        if(snakes.containsKey(currentPosition)) {
            player.setCurrentPosition(snakes.get(currentPosition));
            processTurn(player,player.getCurrentPosition());
        }
        if(ladders.containsKey(currentPosition)) {
            player.setCurrentPosition(ladders.get(currentPosition));
            processTurn(player,player.getCurrentPosition());
        }
    }
}
