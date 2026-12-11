public class Pawn implements Piece{
    Color color;

    public Pawn(Color color) {
        this.color = color;
    }

    @Override
    public boolean validateMove(Cell[][] board, Cell from, Cell to) {
        Integer rowDiff=Math.abs(from.getRow()-to.getRow());
        Integer colDiff=Math.abs(from.getCol()-to.getCol());
        if(this.color==Color.white) {
            return (from.getRow()==1 && rowDiff==2 && colDiff==0) ||
                    (rowDiff==1 && colDiff==0) ||
                    (rowDiff==1 && colDiff==1 && board[to.getRow()][to.getCol()].getPiece()!=null);
        }
        else {
            return (from.getRow()==6 && rowDiff==2 && colDiff==0) ||
                    (rowDiff==1 && colDiff==0) ||
                    (rowDiff==1 && colDiff==1 && board[to.getRow()][to.getCol()].getPiece()!=null);
        }
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
