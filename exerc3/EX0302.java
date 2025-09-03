public class EX0302 {
    public static void main(String[] args) {
        int contagem = 0;
        Xpto a = new Xpto();
        contagem = Xpto.getQtdInst();
        System.out.println(contagem);
        Xpto b = new Xpto();
        contagem = Xpto.getQtdInst();
        System.out.println(contagem);
        Xpto c = new Xpto();
        contagem = Xpto.getQtdInst();
        System.out.println(contagem);
    }    
}
