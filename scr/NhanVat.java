package scr;
public class NhanVat {
    private String ten;
    private double mau;
    private double sucManh;

    public NhanVat(){}
    public NhanVat(String ten, double sucManh){
        this.mau = 100;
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
    public void setMau(double sucManh){
        this.mau -= sucManh;
    }
    public void gioiThieu(){
        System.out.println("Ten: " + this.ten + ",  Mau: " + this.mau + ", Suc manh: "+ this.sucManh);

    }
    public void tanCong(NhanVat x){
        if(x.getMau()<=0){
            System.out.println("Nhan vat da chet.");
        }else{
            x.setMau(this.sucManh);
        }
    }
}
