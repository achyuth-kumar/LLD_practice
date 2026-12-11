public class GameServiceImpl implements Game{
    Player blackPlayer,whitePlayer;
    Cell [][] board;
    Integer m,n;

    public GameServiceImpl(Player blackPlayer, Player whitePlayer, Cell[][] board, Integer m, Integer n) {
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.board = board;
        this.m = m;
        this.n = n;
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                this.board[i][j]=new Cell(i,j);
            }
        }
    }


    @Override
    public void startGame(Piece piece, Integer startX, Integer startY, Integer endX, Integer endY) {
        for(int j=0;j<n;j++) {
            board[1][j].setPiece(new Pawn(Color.white));
            board[6][j].setPiece(new Pawn(Color.black));
        }
        board[0][0].setPiece(new Rook(Color.white));
        board[0][1].setPiece(new Knight(Color.white));
        board[0][2].setPiece(new Bishop(Color.white));
        board[0][3].setPiece(new King(Color.white));
        board[0][4].setPiece(new Queen(Color.white));
        board[0][5].setPiece(new Bishop(Color.white));
        board[0][6].setPiece(new Knight(Color.white));
        board[0][7].setPiece(new Rook(Color.white));

        board[7][0].setPiece(new Rook(Color.black));
        board[7][1].setPiece(new Knight(Color.black));
        board[7][2].setPiece(new Bishop(Color.black));
        board[7][3].setPiece(new King(Color.black));
        board[7][4].setPiece(new Queen(Color.black));
        board[7][5].setPiece(new Bishop(Color.black));
        board[7][6].setPiece(new Knight(Color.black));
        board[7][7].setPiece(new Rook(Color.black));

        boolean turn=true;
        while(!isCheckMate() && !isStaleMate()) {
            processTurn(piece, startX, startY, endX, endY);
            turn=!turn;
        }
        if(isCheckMate()){
            System.out.println("Winner : "+(turn?whitePlayer.getName():blackPlayer.getName()));
        }
        if(isStaleMate()) {
            System.out.println("Chess ended in stalemate");
        }
    }

    @Override
    public void processTurn(Piece piece, Integer startX, Integer startY, Integer endX, Integer endY) {
        Cell from=new Cell(startX,startY);
        Cell to=new Cell(endX,endY);
        if(piece.validateMove(board,from,to)) {
            board[startX][startY].setPiece(null);
            board[endX][endY].setPiece(piece);
        }
        else {
            System.out.println("Invalid Move");
        }
    }

    @Override
    public boolean isCheckMate() {
        return true;
    }

    @Override
    public boolean isStaleMate() {
        return true;
    }
}
