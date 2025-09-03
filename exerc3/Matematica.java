public class Matematica {
    public static double pi(int n) {
        double pi = 0, termo = 0;
        for (int i=0; i<n;i++) {
            termo = 1.0/ (2.0*i+1.0);
            if (i%2 == 1) {
                termo *= -1;
            }
            
            // System.out.println("termo metodo: " + termo);
            pi += termo;
        }
        pi *= 4;
        // System.out.println("pi do metodo: " + pi);
        return pi;
    }
}
