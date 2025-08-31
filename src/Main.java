//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Main m = new Main();

        System.out.println("Adição: "+ m.adicao());
        System.out.println("Subtracao: "+ m.subtracao());
        System.out.println("Multiplicação: "+ m.multiplicacao());
        System.out.println("Divisão: "+m.divisao());
        System.out.println("Resto Divisão: "+m.resto());
    }
    int num1 = 15;
    int num2 = 7;

    public int adicao() {
        return num1 + num2;
    }
    public int subtracao() {
        return num1 - num2;
    }
    public int multiplicacao() {
        return num1 * num2;
    }
    public double divisao() {
        return (double) num1 / num2;
    }
    public int resto () {
        return num1 % num2;
    }


}