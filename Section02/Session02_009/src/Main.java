import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào một chữ số bất kì");
        int n = sc.nextInt();
        int tong = 0;
        int checkNumber = n;
        int i = 0;

        if (n >= 0) {
            while (Math.pow(10, i) < checkNumber) {
                i = i + 1;
            }
            System.out.println("số nhập vào có " + i + " chữ số");
            while (n > 0) {
                tong = (int) (tong + Math.pow((n % 10), i));
                n = n / 10;
            }

            if (checkNumber == tong) {
                System.out.println("Số bạn đã nhập vào là một số Narcissistic ");
            } else {
                System.out.println("Số bạn đã nhập vào không phải là một số Narcissistic ");
            }
        } else {
            System.out.println("Số bạn đã nhập không phù hợp ");
        }
    }
}