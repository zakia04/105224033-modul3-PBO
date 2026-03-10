import java.util.Scanner;
public class pendonor {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Usia pendonor: ");
        int usia = input.nextInt();

        System.out.print("Masukkan Berat Badan pendonor: ");
        double beratBadan = input.nextDouble();

        System.out.print("Masukkan Kadar Hemogoblin pendonor: ");
        double kadarHemoglobin = input.nextDouble();
        
        if (usia > 17){
            System.out.println("Usia memenuhi kriteria");
            if (beratBadan > 50){
                System.out.println("Berat Badan memenuhi kriteria");
                if (kadarHemoglobin > 12.5){
                    System.out.println("Kadar Hemoglobin memenuhi kriteria");
                }else {
                    System.out.println("Kadar Hemoglobin tidak memenuhi kriteria");
                } 
            } else {
                System.out.println("Berat Badan tidak memenuhi kriteria");
            }
        } else {
            System.out.println("Usia tidak memenuhi kriteria");
        }
    
        input.close();
    }
}
