package PraktikumPemlan.Modul6.SoalPraktikum;

import java.time.LocalDate;

public class Pekerja extends Manusia {
    private double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja(double gaji, int year, int month, int day, int jumlahAnak,
                   String nama, String nik, boolean jenisKelamin, boolean menikah){
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = LocalDate.of(year, month, day);
        this.jumlahAnak = jumlahAnak;
    }

    // Getter & Setter
    public double getGajiPokok() { return gaji; }
    public void setGaji(double gaji) { this.gaji = gaji; }

    public LocalDate getTahunMasuk() { return tahunMasuk; }
    public void setTahunMasuk(LocalDate tahunMasuk) { this.tahunMasuk = tahunMasuk; }

    public int getJumlahAnak() { return jumlahAnak; }
    public void setJumlahAnak(int jumlahAnak) { this.jumlahAnak = jumlahAnak; }

    public double getBonus(){
        int lamaKerja = LocalDate.now().getYear() - tahunMasuk.getYear();

        if(lamaKerja <= 5) return gaji * 0.05;
        else if(lamaKerja <= 10) return gaji * 0.10;
        else return gaji * 0.15;
    }

    public double getGaji(){
        return gaji + getBonus() + (jumlahAnak * 20);
    }

    @Override
    public double getPendapatan(){
        return super.getPendapatan() + getGaji();
    }

    @Override
    public String toString(){   
        return "nama           : " + getNama() +
                "\nnik            : " + getNik() +
                "\njenisKelamin   : " + (isJenisKelamin() ? "Laki-laki" : "Perempuan") +
                "\npendapatan     : " + getPendapatan() +
                "\ntahun masuk    : " + tahunMasuk.getDayOfMonth() + " " +
                                        tahunMasuk.getMonthValue() + " " +
                                        tahunMasuk.getYear() +
                "\njumlah anak    : " + jumlahAnak +
                "\ngaji           : " + gaji;
    }
}
