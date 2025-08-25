import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    Scanner sc = new Scanner(System.in);
    System.out.println("nhập một số có 3 chữ số bất kì");
    int n = sc.nextInt();
    int hundreds,tens,units;
    String a = "",b = "",c = "";

    if(n<=99 || n>=1000) {
        System.err.println("Số nhập vào không phải là số có 3 chữ số!!!");
    }else{
        hundreds = n / 100;
        tens = (n % 100)/10;
        units = n % 10;
        switch (hundreds){
            case 1: a="mot tram ";break;
            case 2: a="hai tram ";break;
            case 3: a="ba tram ";break;
            case 4: a="bon tram ";break;
            case 5: a="nam tram ";break;
            case 6: a="sau tram ";break;
            case 7: a="bay tram ";break;
            case 8: a="tam tram ";break;
            case 9: a="chin tram ";break;
        }
        switch (tens){
            case 0: b="le ";break;
            case 1: b="muoi ";break;
            case 2: b="hai muoi ";break;
            case 3: b="ba muoi ";break;
            case 4: b="bon muoi ";break;
            case 5: b="nam muoi ";break;
            case 6: b="sau muoi ";break;
            case 7: b="bay muoi ";break;
            case 8: b="tam muoi ";break;
            case 9: b="chin muoi ";break;
        }
        switch (units){
            case 0: c="";break;
            case 1: c="mot";break;
            case 2: c="hai";break;
            case 3: c="ba";break;
            case 4: c="bon";break;
            case 5: c="nam";break;
            case 6: c="sau";break;
            case 7: c="bay";break;
            case 8: c="tam";break;
            case 9: c="chin";break;
        }
        System.out.println( a + b + c );
        }
    }
}