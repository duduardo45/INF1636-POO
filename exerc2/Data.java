public class Data {
    int dia;
    int mes;
    int ano;

    public Data(int d, int m, int a) {
        dia = d;
        mes = m;
        ano = a;
    }

    public int get(int e) {
        if (e == 1) {
            return dia;
        } else if (e == 2) {
            return mes;
        } else if (e == 3) {
            return ano;
        }
        return -1;
    }

    public String getString() {
        String result = Integer.toString(dia);
        result += "/" + Integer.toString(mes);
        result += "/" + Integer.toString(ano);
        return result;
    }
}
