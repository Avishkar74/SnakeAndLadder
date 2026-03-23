public class Cell {
    private final int index;
    private IBoardElement element;

    public Cell(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public boolean hasElement() {
        return element != null;
    }

    public IBoardElement getElement() {
        return element;
    }

    public void setElement(IBoardElement element) {
        this.element = element;
    }
}
