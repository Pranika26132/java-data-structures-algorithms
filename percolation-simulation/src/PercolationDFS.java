import java.util.Stack;

public class PercolationDFS extends PercolationDefault {

    public PercolationDFS(int size) {
        super(size);
    }

    @Override
    protected void search(int row, int col) {

        if (!inBounds(row, col)) return;
        if (isFull(row, col) || !isOpen(row, col)) return;

        Stack<int[]> stack = new Stack<>();

        myGrid[row][col] = FULL;
        stack.push(new int[]{row, col});

        int[] rd = {-1, 0, 0, 1};
        int[] cd = {0, -1, 1, 0};

        while (!stack.isEmpty()) {

            int[] current = stack.pop();

            int r = current[0];
            int c = current[1];

            for (int k = 0; k < 4; k++) {

                int nr = r + rd[k];
                int nc = c + cd[k];

                if (inBounds(nr, nc) &&
                    isOpen(nr, nc) &&
                    !isFull(nr, nc)) {

                    myGrid[nr][nc] = FULL;
                    stack.push(new int[]{nr, nc});
                }
            }
        }
    }
}