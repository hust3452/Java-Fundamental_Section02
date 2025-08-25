import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập vào số nguyên từ 1-7");
        int n = sc.nextInt();

        switch (n){
            case 1: System.out.println("Chủ nhật");break;
            case 2: System.out.println("Thứ hai");break;
            case 3: System.out.println("Thứ ba");break;
            case 4: System.out.println("Thứ tư");break;
            case 5: System.out.println("Thứ năm");break;
            case 6: System.out.println("Thứ sáu");break;
            case 7: System.out.println("Thứ bảy");break;
            default:System.out.println("Số bạn nhập vào không xác định");
        }
    }
}