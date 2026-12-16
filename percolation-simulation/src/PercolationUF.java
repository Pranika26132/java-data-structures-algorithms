public class PercolationUF implements IPercolate {

    private boolean[][] myGrid;
    private int myOpenCount;
    private IUnionFind myFinder;
    private final int VTOP;
    private final int VBOTTOM;

    public PercolationUF(IUnionFind finder, int size) {
        myGrid = new boolean[size][size];
        myOpenCount = 0;
        myFinder = finder;
        VTOP = size * size;
        VBOTTOM = size * size + 1;

        myFinder.initialize(size * size + 2);
    }

    private boolean inBounds(int row, int col) {
        return row >= 0 && row < myGrid.length &&
               col >= 0 && col < myGrid.length;
    }

    private int index(int row, int col) {
        return row * myGrid.length + col;
    }

    @Override
    public boolean isOpen(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException();
        }

        return myGrid[row][col];
    }

    @Override
    public boolean isFull(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException();
        }

        return myFinder.connected(index(row, col), VTOP);
    }

    @Override
    public boolean percolates() {
        return myFinder.connected(VTOP, VBOTTOM);
    }

    @Override
    public int numberOfOpenSites() {
        return myOpenCount;
    }

    @Override
    public void open(int row, int col) {

        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException();
        }

        if (isOpen(row, col)) {
            return;
        }

        myGrid[row][col] = true;
        myOpenCount++;

        int current = index(row, col);

        if (row == 0) {
            myFinder.union(current, VTOP);
        }

        if (row == myGrid.length - 1) {
            myFinder.union(current, VBOTTOM);
        }

        int[] rd = {-1, 0, 0, 1};
        int[] cd = {0, -1, 1, 0};

        for (int k = 0; k < 4; k++) {

            int nr = row + rd[k];
            int nc = col + cd[k];

            if (inBounds(nr, nc) && isOpen(nr, nc)) {
                myFinder.union(current, index(nr, nc));
            }
        }
    }
}