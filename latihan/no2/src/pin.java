import java.util.Scanner;

public class pin {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        final int pin = 233455;
        int p = 0;
        while (p != 3 ){
            System.out.print("Enter your pin: ");
            int pinkunci = input.nextInt();
            
            if (pinkunci == pin){
                System.out.println("PIN sama");
                break;
            }
            p++;
        }

    }

}
