public class PegawaiTetap extends Pegawai {
    // attribute
    private double gajiBulanan;

    // constructor
    public PegawaiTetap(String idPegawai, String nama, String posisi, double gajiBulanan){
        super(idPegawai, nama, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    // getter dan setter
    public double getGajiBulanan(){
        return gajiBulanan;
    }

    public void setGajiBulanan(double gajiBulanan){
        this.gajiBulanan = gajiBulanan;
    }

    // implementasi method abstract di class turunan
    @Override
    public double hitungGaji(){
        return gajiBulanan;
    }
}
