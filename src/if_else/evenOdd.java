package if_else;

import java.util.Scanner;

public class evenOdd {

    static void main() {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();

        if(a%2==0){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }

}
