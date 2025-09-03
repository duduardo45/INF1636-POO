public class Socio {
    String nome, endereco, dtNasc;
    int matric;
    public Socio(int x) {
        matric = x;
    }
    String getMatric() {
        int digito = this.matric%10;
        int num = this.matric/10;
        return Integer.toString(num) + "-" + Integer.toString(digito);
    }
}
