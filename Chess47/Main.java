public class Main {
    public static void main(String[] args) {
        Player blackPlayer=new Player(1,"Achyuth",Color.black);
        Player whitePlayer=new Player(2,"Kumar",Color.white);
        Game game=new GameServiceImpl(blackPlayer,whitePlayer,new Cell[8][8],8,8);
        game.startGame(new Pawn(Color.white),1,1,2,2);

    }
}
