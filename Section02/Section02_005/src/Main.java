import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhập vào tháng có giá trị từ 1-12 ");
        int n= sc.nextInt();

        switch (n){
            case 1:System.out.println("Tháng 1 có 31 ngày");break;
            case 2:System.out.println("Tháng 2 có 28 or 29 ngày");break;
            case 3:System.out.println("Tháng 3 có 31 ngày");break;
            case 4:System.out.println("Tháng 4 có 30 ngày");break;
            case 5:System.out.println("Tháng 5 có 31 ngày");break;
            case 6:System.out.println("Tháng 6 có 30 ngày");break;
            case 7:System.out.println("Tháng 7 có 31 ngày");break;
            case 8:System.out.println("Tháng 8 có 31 ngày");break;
            case 9:System.out.println("Tháng 9 có 30 ngày");break;
            case 10:System.out.println("Tháng 10 có 31 ngày");break;
            case 11:System.out.println("Tháng 11 có 30 ngày");break;
            case 12:System.out.println("Tháng 12 có 31 ngày");break;
            default:System.out.println("Tháng nhập vào không hợp lê");
        }
    }
}