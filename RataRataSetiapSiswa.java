import java.util.Scanner;

public class RataRataSetiapSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Jumlah Siswa: ");
        int jumlahsiswa = input.nextInt();
        int temp = 0;
        for (int i =1; i <= jumlahsiswa; i++ ) {
            System.out.println("Masukan NIlai Siswa: "+i);
            double nilaisiswa = input.nextDouble();
            temp += nilaisiswa;
        }
        double ratarata = temp / jumlahsiswa;
        System.out.println("Rata-Rata Nilai Siswa: "+ratarata);
        input.close();
    }
}
