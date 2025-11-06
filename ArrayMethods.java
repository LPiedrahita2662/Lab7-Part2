import java.util.Arrays;

/**
 * ArrayMethods class does the following:
 * 1) Method count uses a for loop to count the number of elements in the myArray.
 * 2) Method sum uses a for loop to calculate the total value of the all the elements of myArray added together.
 * 3) Method average calculates the average value in the array, dividing sum by count.
 * 4) findMax method uses a for loop to determine the highest value in the array.
 * 5) findIndexOfMax method uses similar for loop to find index of the of highest value in the array.
 * 6) findAll method in part 2 uses two for loops to determine the count of occures the parameter variable, key, has in the array.
 * 7) findLast method uses a for loop to determine the last value using the parameter key.
 * 8) copyArray method uses Array.copyOf to create an array that is identical to myArray.
 * 9) reverseArray method uses a for loop to reverse the values in the copyArray and stores it in the reversedArray.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 11/5/2025
 */

public class ArrayMethods
{
    int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    
    /**
     * This method uses a for loop to calculate the count of integers in the myArray array.
     * @return The count of numbers in the array.
     */
    public int count()
    {
        int count = 0;
        
        for (int index = 0; index < myArray.length; index++)
        {
            count++;
        }
    
        return count;
    }
    
    /**
     * The sum method uses a for loop to add all the values of array storing them in total.
     * @return The total value of all array values added together.
     */
    public int sum()
    {
        int total = 0;
        
        for (int index = 0; index < myArray.length; index++)
        {
            total += myArray[index];
        }
        
        return total;
    }
    
    /**
     * The average method divides the sum by the count and returns the value.
     * @return The value of the sum divided by the count.
     */
    public double average()
    {
        return (double) sum() / count();
    }
    
    /**
     * The findMax method uses a for loop to determine the maximum value from the array.
     * @return The maximum value in the array.
     */
    public int findMax()
    {
        int max = myArray[0];
        
        for (int index = 1; index < myArray.length; index++)
        {
            if (myArray[index] > max)
            {
                max = myArray[index];
            }
        }
        
        return max;
    }
    
    /**
     * The findIndexOfMax method uses a for loop to determine the index of the maximum value from the array.
     * @return The index of the maximum value of the array.
     */
    public int findIndexOfMax ()
    {
        int max = myArray[0];
        int indexOfMax = 0;
        
         for (int index = 1; index < myArray.length; index++)
        {
            if (myArray[index] > max)
            {
                max = myArray[index];
                indexOfMax = index;
            }
        }
        
        return indexOfMax;
    }
    
    /**
     prints an int array, nicely formatted
     @param inArray int array to print
     */
     public void print(int[ ] inArray)
     {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
        {
            System.out.print(inArray[i] + ", ");
        }
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
        {
            System.out.print(inArray[i]);
        }
        
        System.out.println("}");
    }
    
    /**
     * The getArray method uses a return statement to return the original array.
     * @return The original myArray array.
     */
    public int[] getArray()
    {
        return myArray;
    }
    
    /**
     * The findAll method uses two for loops to determine the count of occures the parameter variable, key, has in the array.
     * @param key The value for the searching number.
     * @return target The array that holds the indexs of the found numbers.
     */
    public int[] findAll(int key)
    {
        int count = 0;
        
        for (int index = 1; index < myArray.length; index++)
        {
            if (myArray[index] == key)
            {
                count++;
            }
        }
        
        int[] target = new int[count];
        int spot = 0;
        
        for (int index = 1; index < myArray.length; index++)
        {
            if (myArray[index] == key)
            {
                target[spot] = index;
                spot++;
            }
        }
        
        return target;
    }
    
    /**
     * The findLast method uses a for loop to determine the last value using the parameter key.
     * @param key The given int value that is searched for in the array.
     * @return index The index of the rightmost found value that is the same as the key value.
     */
    public int findLast (int key)
    {
        for (int index = myArray.length - 1; index >= 0; index--)
        {
            if (myArray[index] == key)
            {
                return index;
            }
        }
        return -1;
    }
    
    /**
     * The copyArray method uses Array.copyOf to create an array that is identical to myArray.
     * @return copyArray The array that is an identical copy to myArray.
     */
    public int[] copyArray()
    {
        int[] copyArray = Arrays.copyOf(myArray, myArray.length);
        
        return copyArray;        
    }
    
    /**
     * The reverseArray method uses a for loop to reverse the values in the copyArray and stores it in the reversedArray.
     * @param inArray The array parameter that is holding the copyArray.
     * @return reversedArray The array that holds the reversed value from copyArray.
     */
    public int[] reverseArray (int[] inArray)
    {
        int[] reversedArray = new int[inArray.length];
        
        for (int index = 0; index < inArray.length; index++)
        {
            reversedArray[index] = inArray[inArray.length - 1 - index];
        }
        
        return reversedArray;
    }
}