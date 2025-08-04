public class LeituraInvalidaException extends Exception{
    LeituraInvalidaException(int index, double temperatura){
        super("Leitura inválida na posição: " + index + "; " + temperatura + "°C");
    }
}
