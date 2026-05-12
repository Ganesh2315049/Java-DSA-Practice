import java.util.*;
public class pattern20 {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int s = 2 * ( n - 1);
    for(int i = 0;i < n;i++){
        for(int j = 0;j <= i;j++){
            System.out.print("*");
        }
        for(int j = 0 ;j <= s;j++){
            System.out.print(" ");
        }
        for(int j = i;j >= 0;j--){
        System.out.print("*");
        }
        System.out.println();
        s -= 2;
    }
    s = 2;
    for(int i = n - 2;i >= 0;i--){
        for(int j = 0;j <= i;j++){
            System.out.print("*");
        }
        for(int k = 0;k < s;k++){
            System.out.print(" ");
        }
        for(int j = i;j >= 0;j--){
        System.out.print("*");
        }
        System.out.println();
        s += 2;
    }
  }  
}
