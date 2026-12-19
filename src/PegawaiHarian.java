public class PegawaiHarian extends Pegawai {
    // attribute
    private double upahPerjam;
    private int jamKerja;

    // constructor
    public PegawaiHarian(String idPegawai, String nama, String posisi, double upahPerjam, int jamKerja){
        super(idPegawai, nama, posisi);
        this.upahPerjam = upahPerjam;
        this.jamKerja = jamKerja;
    }

    // getter dan setter
    public double getUpahPerjam(){
        return upahPerjam;
    }

    public void setUpahPerjam(double upahPerjam){
        this.upahPerjam = upahPerjam;
    }

    public double getJamKerja(){
        return jamKerja;
    }

    public void setJamKerja(int jamKerja){
        this.jamKerja = jamKerja;
    }

    // implementasi method abstract di class turunan
    @Override
    public double hitungGaji(){
        return upahPerjam * jamKerja;
    }
}
