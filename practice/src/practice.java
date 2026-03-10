import java.util.Scanner;
public class practice {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // System.out.print("Masukkan Usia pendonor: ");
        // int usia = input.nextInt();

        // if (usia > 17){
        //     System.out.println("Usia memenuhi kriteria");
        //     System.out.print("Masukkan Berat Badan pendonor: ");
        //     double beratBadan = input.nextDouble();
        //     if (beratBadan > 50){
        //         System.out.println("Berat Badan memenuhi kriteria");
        //         System.out.print("Masukkan Kadar Hemogoblin pendonor: ");
        //         double kadarHemoglobin = input.nextDouble();
        //         if (kadarHemoglobin > 12.5){
        //             System.out.println("Kadar Hemoglobin memenuhi kriteria");
        //         }else {
        //             System.out.println("Kadar Hemoglobin tidak memenuhi kriteria");
        //         } 
        //     } else {
        //         System.out.println("Berat Badan tidak memenuhi kriteria");
        //     }
        // } else {
        //     System.out.println("Usia tidak memenuhi kriteria");
        // }

        // int day = 1; 
        // switch (day){
        //     case 1: // tipe data yang digunakan harus sama dengan tipe data yang ada pada case
        //         System.out.println("senin");
        //         break;
        //     case 2:
        //         System.out.println("selasa");
        //         break;
        //     case 3:
        //         System.out.println("rabu");
        //         break;        
        //     case 4:
        //         System.out.println("kamis");
        //         break;
        //     case 5:
        //         System.out.println("jumat");
        //         break;
        //     case 6:
        //         System.out.println("sabtu");
        //         break;
        //     case 7:
        //         System.out.println("minggu");
        //         break;        
        // }
    
        for (int i = 0; i < 3; i++){
            System.out.println("Perulangan ke-" + i);
        }
        System.out.println("\n");        

        int j = 0;
        while (j < 3) {
            System.out.println("Perulangan ke-" + (j+1));
            j++;
        }

        System.out.println("\n");        
        int k = 0;
        do{
            System.out.println("Perulangan ke-" + (k+1));
            k++;
        } while (k < 3);

        input.close();
    }
}
