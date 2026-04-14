package PraktikumPemlan.Modul6.SoalPraktikum;

public class Manager extends Pekerja {
    private String departemen;

    public Manager(String departemen, double gaji, int year, int month, int day, int jumlahAnak, String nama, String nik, boolean jenisKelamin, boolean menikah){
        super(gaji, year, month, day, jumlahAnak, nama, nik, jenisKelamin, menikah);
        this.departemen = departemen;
    }

    // Getter & Setter
    public String getDepartemen() { return departemen; }
    public void setDepartemen(String departemen) { this.departemen = departemen; }

    @Override
    public double getPendapatan(){
        return super.getPendapatan() + (0.1 * getGajiPokok());
    }

    @Override
    public String toString(){
        return "nama           : " + getNama() +
                "\nnik            : " + getNik() +
                "\njenisKelamin   : " + (isJenisKelamin() ? "Laki-laki" : "Perempuan") +
                "\npendapatan     : " + getPendapatan() +
                "\ntahun masuk    : " + getTahunMasuk().getDayOfMonth() + " " + getTahunMasuk().getMonthValue() + " " + getTahunMasuk().getYear() +
                "\njumlah anak    : " + getJumlahAnak() +
                "\ngaji           : " + getGajiPokok() +
                "\ndepartemen     : " + departemen;
    }
}