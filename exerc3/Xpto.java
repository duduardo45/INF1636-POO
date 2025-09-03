public class Xpto {
    static int contInst=0;
    
    public Xpto() {
        contInst++;
    }

    public static int getQtdInst() {
        return contInst;
    }
}
