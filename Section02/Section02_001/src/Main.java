import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập vào một số nguyên bất kì");
        int n = sc.nextInt();

        if (n==0){
            System.out.println("Số không phải chẵn cũng không phải lẻ");
        }else{
            if (n%2==0){
            System.out.println("Số [n] là số chẵn");
        }else {
                System.out.println("Số [n] là số lẻ");
            }
        }
    }
}