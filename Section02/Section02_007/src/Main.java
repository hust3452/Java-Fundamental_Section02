import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Scanner sc = new Scanner(System.in);
        System.out.println("nhập vào cạnh thứ nhất ");
        int a = sc.nextInt();
        System.out.println("nhập vào cạnh thứ hai ");
        int b = sc.nextInt();
        System.out.println("nhập vào cạnh thứ ba ");
        int c = sc.nextInt();

        if(a<0 || b<0 || c<0){
            System.out.println("ba cạnh không tạo thành tam giác");
        }
        else if(a + b <= c || a + c <= b || a + c <= b) {
            System.out.println("ba cạnh không tạo thành tam giác");
        }else if(a + b > c || a + c > b || a + c > b) {
            if (a == b) {
                if (a == c) {
                    System.out.println("Tam giác đều");
                } else if ((a * a + b * b) == c * c) {
                    System.out.println("Tam giác vuông");
                } else {
                    System.out.println("Tam giác cân ");
                }
            } else {
                if (b == c) {
                    if ((c * c + b * b) == a * a) {
                        System.out.println("Tam giác vuông");
                    } else {
                        System.out.println("Tam giác cân ");
                    }
                } else {
                    if ((a * a + b * b) == c * c || (c * c + b * b) == a * a || (a * a + c * c) == b * b) {
                        System.out.println("Tam giác vuông");
                    } else {
                        System.out.println("Tam giác thường");
                    }
                }
            }
        }

    }
}