public class Bishop implements Piece{
    Color color;

    public Bishop(Color color) {
        this.color = color;
    }

    @Override
    public boolean validateMove(Cell[][] board, Cell from, Cell to) {
        Integer rowDiff=Math.abs(from.getRow()-to.getRow());
        Integer colDiff=Math.abs(from.getCol()-to.getCol());
        return (rowDiff==colDiff);
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
