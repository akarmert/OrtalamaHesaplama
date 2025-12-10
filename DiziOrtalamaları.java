import java.util.Scanner;

public class DiziOrtalamaları {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dizinin eleman sayisini giriniz: ");
        int N = input.nextInt();
        if (N <= 1) {
            System.out.println("Eleman sayisi ortalama hesapladigimiz icin en az 2 olmalidir!");
            return;
        }
        int[] dizi = new int[N];
        int toplam = 0;
        long carpim = 1;
        System.out.println("Dizinin elemanlarini giriniz: ");
        for (int i = 0; i < dizi.length ; i++) {
            System.out.print(i+ " Indisli eleman: ");
            dizi[i] = input.nextInt();
            if (dizi[i] <= 0) {
                System.out.println("Aritmetik ve harmonik ortalama hesaplarken elemanlar 1'den büyük olmalidir!");
                return;
            }
            toplam += dizi[i];
            carpim *= dizi[i];
        }
        
        //Aritmatik ortalaması
        double Aortalama = (double) toplam / dizi.length;
        //Geometrik ortalaması
        double n = N;
        double Geortalama = Math.pow(carpim, 1.0/n);
        //Harmonik ortalaması
        double terstoplam = 0;
        for (int i = 0; i <dizi.length; i++) {
            terstoplam += 1.0/dizi[i];
        }
        double Hortalama = n/terstoplam;
        System.out.println("Aritmetik ortalama= " +Aortalama+ " ,Geometrik ortalama= " +Geortalama+ " ,Harmonik ortalama= " +Hortalama);
    }
}
