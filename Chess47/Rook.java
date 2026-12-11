public class Rook implements Piece{
    Color color;

    public Rook(Color color) {
        this.color = color;
    }

    @Override
    public boolean validateMove(Cell[][] board, Cell from, Cell to) {
        Integer rowDiff=Math.abs(from.getRow()-to.getRow());
        Integer colDiff=Math.abs(from.getCol()-to.getCol());
        return (from.getRow()==to.getRow()) || (from.getCol()==to.getCol());
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
