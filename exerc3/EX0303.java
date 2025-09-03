public class EX0303 {

    public double obtemPi(int n) {
        return Matematica.pi(n);
    }
    public static void main(String[] args) {
        double pi, local_pi;
        for (int i=1;i<=20;i++) {
            pi = Matematica.pi(11*i);
            local_pi = obtemPi(i);
            System.out.println("pi: "+pi);
        }
    }
}
