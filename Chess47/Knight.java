public class Knight implements Piece{
    Color color;

    public Knight(Color color) {
        this.color = color;
    }

    @Override
    public boolean validateMove(Cell[][] board, Cell from, Cell to) {
        Integer rowDiff=Math.abs(from.getRow()-to.getRow());
        Integer colDiff=Math.abs(from.getCol()-to.getCol());
        return (rowDiff==2 && colDiff==1) || (rowDiff==1 && colDiff==2);
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
