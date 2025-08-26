public class Hcn{
    private int d;
    private int r;
    public Hcn(int d, int r){
        this.d = d;
        this.r = r;
    }
    public Boolean Ktr(){
        return d>0 && r>0;
    }
    public int S() {
        return d*r;
    }
    public int P() {
        return (d+r)*2;
    }
    public void kq(){
        if (Ktr()) {
            System.out.println("Chu vi: "+P());
            System.out.println("Diện tích: " + S());
        }  else {
            System.out.println("Chiều dài và chiều rộng không phải số nguyên dương");}
    }
    public static void main(String[] args){
        int d= Integer.parseInt(args[0]);
        int r= Integer.parseInt(args[1]);
        Hcn hcn = new Hcn(d,r);
        hcn.kq();
    }
}