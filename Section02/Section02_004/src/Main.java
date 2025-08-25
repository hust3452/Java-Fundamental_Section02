import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Scanner sc = new Scanner(System.in);
        int age =0;
        do {
            System.out.println(" Vui lòng nhập vào một số nguyên  và lớn hơn 0 ");
            if (sc.hasNextInt()) {
                age = sc.nextInt();
                if (age < 0) {
                    System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0.");

                }
            } else {
                System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0.");
                sc.next();
            }
            }while (age <= 0) ;
            System.out.println("Tuổi của bạn là : " + age);
        }
    }