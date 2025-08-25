import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int i = sc.nextInt();
        int n = Math.abs(i);
        int tong = 0;

        while (n > 0) {
            int chu_so_cuoi = n % 10;
            tong = tong + chu_so_cuoi;
            n = n / 10;
        }
        System.out.printf("tổng các chữ số của dãy số đã nhập vào là %s",tong);
    }
}