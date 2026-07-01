package javapractice.interviews;


import java.util.Arrays;

/**
 * Input - list1 (sorted) = (1,3,5)
 * Input 2 - list2 = (2.4,5,6,7)
 * output = (1,2,3,4,5,5,6,7)
 */
public class AcceldataMergeSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,20}, arr2={2,4,5,6,7};
        int[] finalArr = new int [arr1.length+arr2.length];
        mergeArrays(arr1,arr2,arr1.length,arr2.length,finalArr);
        System.out.println(Arrays.toString(finalArr));
    }

    public static void mergeArrays(int[] arr1, int[] arr2, int n1,
                                   int n2, int[] arr3)
    {
        int i = 0, j = 0, k = 0;

        // Traverse both array
        while (i<n1 && j<n2)
        {
            if (arr1[i] < arr2[j])
                arr3[k++] = arr1[i++];
            else
                arr3[k++] = arr2[j++];
        }

        // Store remaining elements of first array
        while (i < n1)
            arr3[k++] = arr1[i++];

        // Store remaining elements of second array
        while (j < n2)
            arr3[k++] = arr2[j++];
    }
}
