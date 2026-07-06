import scr.NhanVat;

public class App {
    public static void main(String[] args) {
        NhanVat nv1 = new NhanVat("Thor", 50);
        NhanVat nv2 = new NhanVat("Thanos", 20);

        nv2.tanCong(nv1);
        System.out.println("Ten: " + nv2.getTen()+", Mau: "+ nv2.getMau()+",suc manh: "+nv2.getSucManh());
        
    }
}
