public class Main {
    public static void main(String[] args) {
        Pegawai[] daftarPegawai = new Pegawai[4];
        daftarPegawai[0] = new PegawaiTetap("MU0001", "Matheus Cunha", "Penyerang Sayap", 5000000);
        daftarPegawai[1] = new PegawaiTetap("MU0002", "Bryan Mbeumo", "Penyerang Sayap", 3000000);
        daftarPegawai[2] = new PegawaiHarian("MU0003", "Bruno Fernandes", "Gelandang Serang", 10000, 10);
        daftarPegawai[3] = new PegawaiHarian("MU0004", "Marcus Rashford", "Penyerang Tengah", 15000, 15);
    
        System.out.println("== Sistem Manajemen Pegawai Old Trafford ==");
        
        int nomor = 1;
        for(Pegawai p : daftarPegawai){
            System.out.println("Pegawai nomor = " + nomor);
            System.out.println("ID Pegawai = " + p.getIdPegawai());
            System.out.println("Nama Pegawai = " + p.getNama());
            System.out.println("Posisi Pegawai = " + p.getPosisi());
            System.out.println("Gaji Pegawai = " + p.hitungGaji());
            nomor++;
            System.out.println("====");
            System.out.println(" ");
        }
    }
};
