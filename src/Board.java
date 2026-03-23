import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Board {
    private final int size;
    private final int maxCell;
    private final Map<Integer, Cell> cells;

    public Board(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3.");
        }
        this.size = size;
        this.maxCell = size * size;
        this.cells = new HashMap<>();
        for (int i = 1; i <= maxCell; i++) {
            cells.put(i, new Cell(i));
        }
    }

    public int getSize() {
        return size;
    }

    public int getMaxCell() {
        return maxCell;
    }

    public void addElement(IBoardElement element) {
        int start = element.start();
        validateStartCell(start);
        Cell cell = cells.get(start);
        if (cell.hasElement()) {
            throw new IllegalArgumentException("Cell " + start + " already has an element.");
        }
        cell.setElement(element);
    }

    public IBoardElement getElementAt(int cellIndex) {
        if (cellIndex < 1 || cellIndex > maxCell) {
            return null;
        }
        Cell cell = cells.get(cellIndex);
        return cell == null ? null : cell.getElement();
    }

    public Map<Integer, IBoardElement> getElementsByStart() {
        Map<Integer, IBoardElement> byStart = new HashMap<>();
        for (Map.Entry<Integer, Cell> entry : cells.entrySet()) {
            if (entry.getValue().hasElement()) {
                byStart.put(entry.getKey(), entry.getValue().getElement());
            }
        }
        return Collections.unmodifiableMap(byStart);
    }

    private void validateStartCell(int start) {
        if (start <= 1 || start >= maxCell) {
            throw new IllegalArgumentException("Element start must be between 2 and " + (maxCell - 1) + ".");
        }
    }
}
