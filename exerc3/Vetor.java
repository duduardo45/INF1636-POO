

public class Vetor {
    private double x;
    private double y;

    public Vetor() {
        x = 0.0;
        y = 0.0;
    }
    public Vetor(double a, double b) {
        x = a;
        y = b;
    }
    {
        System.out.println("x: "+x + " y: "+y);
    }
    public void soma(Vetor v) {
        this.x += v.x;
        this.y += v.y;
    } 
    public static Vetor soma(Vetor v1, Vetor v2) {
        Vetor res = new Vetor();
        res.x = v1.x + v2.x;
        res.y = v1.y + v2.y;
        return res;
    }
    public void exibe() {
        System.out.println("x: "+x + " y: "+y);
    }
}
