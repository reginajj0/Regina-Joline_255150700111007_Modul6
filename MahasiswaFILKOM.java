package PraktikumPemlan.Modul6.SoalPraktikum;

public class MahasiswaFILKOM extends Manusia {
    private String nim;
    private double ipk;

    public MahasiswaFILKOM(String nim, double ipk, String nama, String nik, boolean jenisKelamin, boolean menikah){
        super(nama, nik, jenisKelamin, menikah);
        this.nim = nim;
        this.ipk = ipk;
    }

    // Getter & Setter
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    public double getBeasiswa(){
        if(ipk >= 3.0 && ipk < 3.5) return 50;
        if(ipk >= 3.5 && ipk <= 4.0) return 75;
        return 0;
    }

    public String getStatus(){
        String angkatan = "20" + nim.substring(0, 2);
        char kode = nim.charAt(6);

        String prodi = switch(kode){
            case '2' -> "Teknik Informatika";
            case '3' -> "Teknik Komputer";
            case '4' -> "Sistem Informasi";
            case '6' -> "Pendidikan Teknologi Informasi";
            case '7' -> "Teknologi Informasi";
            default -> "Unknown";
        };

        return prodi + ", " + angkatan;
    }

    @Override
    public double getPendapatan(){
        return super.getPendapatan() + getBeasiswa();
    }

    @Override
    public String toString(){
        return  "nama           : " + getNama() +
                "\nnik            : " + getNik() +
                "\njenisKelamin   : " + (isJenisKelamin() ? "Laki-laki" : "Perempuan") +
                "\npendapatan     : " + getPendapatan() +
                "\nnim            : " + nim +
                "\nipk            : " + ipk +
                "\nstatus         : " + getStatus();
    }
}
