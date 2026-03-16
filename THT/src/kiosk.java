import java.util.Scanner;

public class kiosk {
    public static void main(String[] args) throws Exception {
    Scanner input = new Scanner(System.in);
        int stokVIP = 5;
        int stokFestival = 25;
        int stokTribune = 35;

        int kategori;
        do{
            System.out.println("\n=== Mesin Tiket Soundfest 2026 ===");
            System.out.println("Stok: VIP (" + stokVIP + ") | Festival (" + stokFestival + ") | Tribune (" + stokTribune + ")");
            System.out.println("1. VIP");
            System.out.println("2. Festival");
            System.out.println("3. Tribune");
            System.out.print("Pilih Kategori Tiket yang dibeli: ");
            kategori = input.nextInt();
        
            switch (kategori) {
                case 1:
                    System.out.print("Masukkan Jumlah Tiket: ");
                    int jumlahVIP = input.nextInt();

                    if (jumlahVIP <= 0){
                        System.out.println("Jumlah tiket tidak valid, Silahkan masukkan jumlah tiket kembali");
                    } else if (jumlahVIP <= stokVIP){
                        int tiketBerhasil = 0;
                        int totalTagihan = 0;
                        boolean batalDarurat = false;

                        for(int i = 1; i <= jumlahVIP; i++){
                            System.out.print("Masukkan Usia (atau -1 untuk batal): ");
                            int usia = input.nextInt();

                            if(usia == -1) {
                                batalDarurat = true;
                                stokVIP += tiketBerhasil;
                                System.out.println("Batal Darurat! Pemesanan Tiket VIP Dibatalkan.");
                                break;
                            }

                            if (usia < 1 || usia > 120) {
                            System.out.println("Usia tidak logis, Silahkan masukkan usia kembali.");
                            i--;
                            } else if (usia >= 18) {
                                stokVIP--;
                                totalTagihan += 1500000;
                                tiketBerhasil++;
                                System.out.println("Tiket VIP ke-" + i + " berhasil dipesan!\n");
                            } else {
                                System.out.println("Maaf, Usia Anda belum mencukupi!\n");
                            }
                        }
                        if(!batalDarurat) {
                            System.out.println("Jumlah Tiket VIP yang berhasil dipesan: " + tiketBerhasil);
                            System.out.println("Total Tagihan: Rp " + totalTagihan);
                        }
                    } else {
                        System.out.println("Maaf, Stok Tiket VIP tidak mencukupi.");
                    }
                    
                    break;

                case 2:
                    System.out.print("Masukkan Jumlah Tiket: ");
                    int jumlahFestival = input.nextInt();

                    if (jumlahFestival <= 0){
                        System.out.println("Jumlah tiket tidak valid, Silahkan masukkan jumlah tiket kembali");
                    } else if (jumlahFestival <= stokFestival){
                        int tiketBerhasil = 0;
                        int totalTagihan = 0;
                        boolean batalDarurat = false;

                    for(int i = 1; i <= jumlahFestival; i++){
                        System.out.print("Masukkan Usia (atau -1 untuk batal): ");
                        int usia = input.nextInt();

                        if(usia == -1) {
                            batalDarurat = true;
                            stokFestival += tiketBerhasil;
                            System.out.println("Batal Darurat! Pemesanan Tiket Festival Dibatalkan.");
                            break;
                        }

                        if (usia < 1 || usia > 120) {
                        System.out.println("Usia tidak logis, Silahkan masukkan usia kembali.");
                        i--;
                        } else if (usia >= 15) {
                            stokFestival--;
                            totalTagihan += 800000;
                            tiketBerhasil++;
                            System.out.println("Tiket Festival ke-" + i + " berhasil dipesan!\n");
                        } else {
                            System.out.println("Maaf, Usia Anda belum mencukupi!\n");
                        }
                        }
                        if(!batalDarurat) {
                            System.out.println("Jumlah Tiket Festival yang berhasil dipesan: " + tiketBerhasil);
                            System.out.println("Total Tagihan: Rp " + totalTagihan);
                        }
                    } else {
                        System.out.println("Maaf, Stok Tiket Festival tidak mencukupi.");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan Jumlah Tiket: ");
                    int jumlahTribune = input.nextInt();
                    int totalTagihan = 0;
                    if (jumlahTribune <= 0){
                        System.out.println("Jumlah tiket tidak valid, Silahkan masukkan jumlah tiket kembali");
                    } else if (jumlahTribune <= stokTribune){
                        stokTribune -= jumlahTribune;
                        totalTagihan = jumlahTribune * 500000;
                        System.out.println("\nTotal Tagihan: Rp " + totalTagihan);
                    } else {
                        System.out.println("Maaf, Stok Tiket Tribune tidak mencukupi.");
                    }
                    break;

                default:
                    System.out.println("Anda Mematikan Mesin.");
            } //kurung switch
        } while(kategori != 4);
    input.close();//nutup scanner
    } //kurung main
} //kurung kiosk




