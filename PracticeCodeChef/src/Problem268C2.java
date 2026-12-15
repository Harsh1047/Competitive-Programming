import java.util.Arrays;
import java.util.Scanner;

public class Problem268C2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
            Arrays.sort(arr);
            int sum = 0;
            for(int i=0;i<n;i++){
                if(i==0) sum+=arr[i];
                else if(2*arr[0] < arr[i]) sum+=2*arr[0];
                else sum+=arr[i];
            }
            System.out.println(sum);
        }
    }
}
