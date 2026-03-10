import java.util.Scanner;

public class atm {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        final int saldoAwal = 500000;

        int menu; 
        do {
            System.out.println("\n=== Menu ATM ===");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. keluar");
            System.out.print("Masukkan pilihan menu: ");
            menu = input.nextInt();

            switch (menu){
                case 1:
                    System.out.println("Saldo Anda: " + saldoAwal);
                    break;
                case 2:
                    System.out.print("Masukkan jumlah setoran: ");
                    int setor = input.nextInt();
                    int totalSaldo = saldoAwal + setor;
                    System.out.println("Total saldo Anda: " + totalSaldo);
                    break;
                case 3:
                    System.out.print("Masukkan jumlah penarikan: ");
                    int tarik = input.nextInt();
                    if (saldoAwal - tarik < 50000){
                        System.out.println("saldo anda kurang untuk melakukan penarikan!");
                    } else {
                        int sisaSaldo = saldoAwal - tarik;
                        System.out.println("Sisa saldo Anda: " + sisaSaldo);
                    }
                    break;        
                case 4:
                    break;
                    default:}

            
        }while (menu != 4);     
        
    }
}