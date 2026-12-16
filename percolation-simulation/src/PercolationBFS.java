import java.util.Queue;
import java.util.LinkedList;

public class PercolationBFS extends PercolationDefault {

    public PercolationBFS(int size) {
        super(size);
    }

    @Override
    protected void search(int row, int col) {

        if (!inBounds(row, col)) return;
        if (isFull(row, col) || !isOpen(row, col)) return;

        Queue<int[]> queue = new LinkedList<>();

        myGrid[row][col] = FULL;
        queue.add(new int[]{row, col});

        int[] rd = {-1, 0, 0, 1};
        int[] cd = {0, -1, 1, 0};

        while (!queue.isEmpty()) {

            int[] current = queue.remove();

            int r = current[0];
            int c = current[1];

            for (int k = 0; k < 4; k++) {

                int nr = r + rd[k];
                int nc = c + cd[k];

                if (inBounds(nr, nc) &&
                    isOpen(nr, nc) &&
                    !isFull(nr, nc)) {

                    myGrid[nr][nc] = FULL;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
    }
}