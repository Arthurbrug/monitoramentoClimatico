//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int index = 10;
        double temperatura = 72.2;
        try {
            validar(index, temperatura);
        } catch (LeituraInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void validar (int index, double temperatura) throws LeituraInvalidaException {
        if (temperatura > 60 || temperatura < -60){
            throw new LeituraInvalidaException(index, temperatura);
        }
    }
}