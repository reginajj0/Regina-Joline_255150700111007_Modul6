package PraktikumPemlan.Modul6.SoalPraktikum;

public class Main {
    public static void main(String[] args) {

        // 1. MANUSIA
        System.out.println("===== MANUSIA =====");

        Manusia m1 = new Manusia("A", "111", true, true);
        Manusia m2 = new Manusia("B", "112", false, true);
        Manusia m3 = new Manusia("C", "113", true, false);

        System.out.println(m1);
        System.out.println();
        System.out.println(m2);
        System.out.println();
        System.out.println(m3);

        // 2. MAHASISWA FILKOM
        System.out.println("\n===== MAHASISWA FILKOM =====");

        MahasiswaFILKOM s1 = new MahasiswaFILKOM("165150600111100", 3.9, "D", "114", true, false);
        MahasiswaFILKOM s2 = new MahasiswaFILKOM("165150400111101", 3.5, "E", "115", false, false);
        MahasiswaFILKOM s3 = new MahasiswaFILKOM("165150300111102", 3.8, "F", "116", false, false);

        System.out.println(s1);
        System.out.println();
        System.out.println(s2);
        System.out.println();
        System.out.println(s3);

        // 3. PEKERJA
        System.out.println("\n===== PEKERJA =====");

        Pekerja p1 = new Pekerja(1000, 2022, 1, 1, 2, "G", "117", true, true);
        Pekerja p2 = new Pekerja(1000, 2016, 3, 2, 0, "H", "118", true, true);
        Pekerja p3 = new Pekerja(1000, 2019, 1, 1, 4, "I", "119", true, true);

        System.out.println(p1);
        System.out.println();
        System.out.println(p2);
        System.out.println();
        System.out.println(p3);

        // 4. MANAGER
        System.out.println("\n===== MANAGER =====");

        Manager mgr = new Manager("HRD", 1000, 2016, 3, 2, 3, "J", "120", true, true);

        System.out.println(mgr);
    }
}