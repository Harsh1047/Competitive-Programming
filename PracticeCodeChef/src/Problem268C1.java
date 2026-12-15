import java.util.Scanner;

public class Problem268C1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++) arr[i] = sc.nextInt();
            int sum = 0;
            int min1 = Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                min1 = Math.min(min1, arr[i]);
                sum += min1;
            }
            System.out.println(sum);
        }
    }
}
