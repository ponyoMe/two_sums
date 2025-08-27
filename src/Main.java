import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int n = scan.nextInt();

        int[] array = new int[n];
        System.out.println("Enter the numbers:");
        for(int i = 0; i<n; i++){
            array[i] = scan.nextInt();
        }

        System.out.println("Enter the target sum: ");
        int targetSum = scan.nextInt();

        Arrays.sort(array);
        int l=0, r=n-1;
        while (l<r){
            if(array[l]+array[r] == targetSum){
                System.out.println(array[l]+" + "+array[r]+" = "+targetSum);
                return;
            } else if (array[l]+array[r]<targetSum) {
                l++;
            }else{
                r--;
            }
        }
    }
}