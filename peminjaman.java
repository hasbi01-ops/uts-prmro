import java.util.Scanner;
public class peminjaman {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int bataspinjam,hari;
    long dendaperhari;
    

    System.out.println("========================================");
    System.out.println("           PERPUSTAKAAN UISI            ");
    System.out.println("========================================");
    System.out.print("Nama peminjam : ");
    String nama = input.nextLine();
    System.out.println("pilih Status : ");
    System.out.println("1.Mahasiswa");
    System.out.println("2.Dosen");
    System.out.print("Pilihan : ");
    int status = input.nextInt();
    if (status == 1){
        System.out.println("Status : Mahasiswa dipilih");
        bataspinjam = 7;
        dendaperhari = 1000;

    }else{
        System.out.println("Status : Dosen dipilih");
        bataspinjam = 10;
        dendaperhari = 500;
        
    }
    int buku = 0;
    for (int i=1 ;i<10;i++){
    System.out.print("Jumlah buku : ");
     buku = input.nextInt();
    if (buku >= 1 && buku <=5){
        break;

    } else{
        System.out.println("Maksimal lima buku! ");;

    }
    }
    System.out.print("Lama pinjam (hari) : ");
    hari = input.nextInt();
    int terlambat = hari - bataspinjam;
    int denda = 0;
    if (terlambat > 0){
        System.out.println("Status : Terlambat "+terlambat + " hari");

    }else{
        System.out.println("Status : tepat waktu");
    }
    System.out.println("Apakah kondisi buku rusak?(Y/N) :");
    System.out.println("1.YA");
    System.out.println("2.TIDAK");
    System.out.print("pilihan : ");
    int kondisibuku = input.nextInt();

    int biayarusak = 0;
    if (kondisibuku == 1  ){
        System.out.println("[Buku rusak dicentang]");
        biayarusak = 20000;
    }else{
        System.out.println("[Buku tidak rusak]");
    
    }
    System.out.print("Denda("+hari+"hari x Rp"+dendaperhari+"x"+buku+"buku)"+"=Rp"+hari*dendaperhari*buku);
    System.out.println("Biaya buku rusak : "+biayarusak);
    System.out.println("Total Denda = "+hari*dendaperhari*buku+biayarusak);
    System.out.println("-------------------------------------------------");
    System.out.println("              REKAP HARI INI                     ");
    System.out.println("-------------------------------------------------");
    System.out.println("Jumlah peminjaman : 2");
    System.out.println("Peminjam terlambat : 1");
    System.out.println("Total Denda : Rp35000");



    }
}
