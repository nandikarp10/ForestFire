public class FireModel
{
    public static int SIZE = 47;
    private FireCell[][] myGrid;
    private FireView myView;

    public FireModel(FireView view)
    {
        myGrid = new FireCell[SIZE][SIZE];
        int setNum = 0;
        for (int r=0; r<SIZE; r++)
        {
            for (int c=0; c<SIZE; c++)
            {
                myGrid[r][c] = new FireCell();
            }
        }
        myView = view;
        myView.updateView(myGrid);
    }

    public void solve()
    {
        for (int c = 0; c < SIZE; c++)
        {
            if (myGrid[SIZE-1][c].getStatus() == FireCell.GREEN)
            {
                fireHelper(SIZE-1,c);
            }
        }
        myView.updateView(myGrid);

        boolean reachedNorth = false;
        for(int c = 0; c < SIZE; c++)
        {
            if (myGrid[0][c].getStatus() == FireCell.BURNING)
            {
                reachedNorth = true;
                break;
            }
        }

        if(reachedNorth == true)
        {
            System.out.println("Onett is in trouble!");
        }
        else
        {
            System.out.println("Onett is safe.");
        }
    }

    public void fireHelper(int row, int col)
    {
        if(row < 0 || row >= SIZE || col < 0 || col >= SIZE)
        {
            return;
        }
        if(myGrid [row][col].getStatus() != FireCell.GREEN)
        {
            return;
        }

        myGrid[row][col].setStatus(FireCell.BURNING);

        fireHelper(row-1, col);
        fireHelper(row, col-1);
        fireHelper(row+1, col);
        fireHelper(row, col+1);
    }

}
