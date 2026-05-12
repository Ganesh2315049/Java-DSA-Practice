import java.util.*;
public class pattern22 {
 public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for(int i = 0;i < 2 * n - 1;i++){
        for(int j = 0;j < 2 * n - 1;j++){
            int t = i;
            int l = j;
            int r = (2 * n - 2) - j;
            int b = (2 * n - 2) - i;
            int min = Math.min(Math.min(t, b), Math.min(l, r));
            System.out.print((n - min) + " ");
        }
        System.out.println();
    }
 }   
}
