public abstract class Pegawai {
    // attribute
    private String idPegawai;
    private String nama;
    private String posisi;

    // constructor
    public Pegawai(String idPegawai, String nama, String posisi) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.posisi = posisi;
    }

    // Getter dan Setter
    public String getIdPegawai(){
        return idPegawai;
    }

    public void setIdPegawai(String idPegawai){
        this.idPegawai = idPegawai;
    }

    public String getNama(){
        return nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getPosisi(){
        return posisi;
    }

    public void setPosisi(String posisi){
        this.posisi = posisi;
    }

    // Method Abstract
    public abstract double hitungGaji();
}
