import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập một số nguyên dương bất kì");
        int n = sc.nextInt();

        if (n<=0){
            System.out.println("Số bạn nhập vào không hợp lệ");
        }else{
            int tong = 0;
            for(int i=0;i<=n;i++){
                tong = tong +i;
            }
            System.out.printf("Giá trị tổng các số 1 đến %d cần tính là %d",n,tong);
        }
        }
    }