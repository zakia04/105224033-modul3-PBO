public class logika {
    public static void main(String[] args) throws Exception {
        int nilai = 75;
        int absensi = 80;
        String kelulusan = (nilai >= 75 && absensi >= 75) ? "Lulus" : "Tidak Lulus";
        System.out.println(kelulusan);
    }
}
