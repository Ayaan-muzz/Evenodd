import java.util.Scanner;
public class Evenodd {
  public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    int Number = scn.nextInt();
    if (Number%2==0) {
        System.out.println("Even");
    }  else {
        System.out.println("Odd");   
    } 
}
} 