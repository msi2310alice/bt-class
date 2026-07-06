package scr;
public class NhanVat {
    private String ten;
    private double mau = 100;
    private double sucManh;

    public NhanVat(){}
    public NhanVat(String ten, double sucManh){
        this.ten = ten;
        this.sucManh = sucManh;
    }
    public String getTen(){
        return this.ten;
    }
    public double getMau(){
        return this.mau;
    }
    public double getSucManh() {
        return this.sucManh;
    }
    public void gioiThieu(){
        System.out.println("Ten: " + this.ten + ",  Mau: " + this.mau);

    }
    public double tanCong(NhanVat x){
        this.mau = this.mau - x.getSucManh();
        return this.mau;
    }
}
