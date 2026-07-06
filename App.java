import scr.NhanVat;

public class App {
    public static void main(String[] args) {
        NhanVat thor = new NhanVat("Thor", 50);
        NhanVat thanos = new NhanVat("Thanos", 20);

        thor.tanCong(thanos);
        System.out.println("Ten: " + thanos.getTen()+", Mau: "+ thanos.getMau()+",suc manh: "+thanos.getSucManh());
        
    }
}
