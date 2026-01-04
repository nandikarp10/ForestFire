import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BacktrackingProbs {
    public static void main(String[] args)
    {
        printBinary(3);
        climbStairs(4);
        campsite(2, 1);
        System.out.println(getMax(new ArrayList<Integer>(Arrays.asList(7, 30, 8, 22, 6, 1, 14)), 19) );
    }

    public static void printBinary(int digits){
        printBinaryHelper(digits, "");
    }

    private static void printBinaryHelper(int digits, String soFar)
    {
        if(digits == 0)
        {
            System.out.println(soFar);
        }
        else
        {
            printBinaryHelper(digits - 1, soFar + 0);
            printBinaryHelper(digits - 1, soFar + 1);


        }
    }

    public static void climbStairs(int steps){
        climbStairsHelper (steps, " ");
    }

    private static void climbStairsHelper(int steps,String strides)
    {
        if (steps <= 1)
        {
            if (steps == 0)
            {
                System.out.println(strides);
            }
            else
            {
                System.out.println(strides + steps);
            }
        }

        else {
            climbStairsHelper(steps-1, strides + "1, ");
            climbStairsHelper(steps - 2, strides + "2, ");
        }
    }

    public static void campsite (int x, int y)
    {
        campsiteHelper(x, y, " ");
    }

    private static void campsiteHelper(int x, int y, String route)
    {
        if (x == 0 && y == 0)
        {
            System.out.println(route);
        }
        else {
            if(x==0)
            {
                campsiteHelper(x, y-1, route + "N ");
            }
            else if (y == 0)
            {
                campsiteHelper(x-1, y, route + "E ");
            }
            else
            {
                campsiteHelper(x, y-1, route + "N ");
                campsiteHelper(x-1, y, route + "E ");
                campsiteHelper(x-1, y-1, route + "NE ");
            }
        }
    }

    public static int getMax (ArrayList<Integer> nums, int limit)
    {
        return getMaxHelper(nums, limit, 0);
    }

    private static int getMaxHelper(ArrayList<Integer> nums, int limit, int sum)
    {
        if(nums.isEmpty())
        {
            return sum;
        }
        else
        {
            if(sum + nums.getFirst() < limit){
                return getMaxHelper(nums, limit, sum + nums.removeFirst());
            }
            else {
                nums.removeFirst();
                return getMaxHelper(nums, limit, sum);
            }
        }
    }



}
