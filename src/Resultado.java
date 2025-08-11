public class Resultado {

    private Evento evento;
    private char resultado;

    public Resultado(Evento evento, char resultado) {
        this.evento = evento;
        this.resultado = resultado;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public char getResultado() {
        return resultado;
    }

    public void setResultado(char resultado) {
        this.resultado = resultado;
    }
}