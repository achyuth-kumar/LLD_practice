public class Queen implements Piece{
    Color color;

    public Queen(Color color) {
        this.color = color;
    }

    @Override
    public boolean validateMove(Cell[][] board, Cell from, Cell to) {
        Integer rowDiff=Math.abs(from.getRow()-to.getRow());
        Integer colDiff=Math.abs(from.getCol()-to.getCol());
        return (from.getRow()==to.getCol()) || (from.getCol()==to.getCol()) ||(rowDiff==colDiff);
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
