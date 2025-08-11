
public class Aposta {

    private Usuario usuario;
    private Evento evento;
    private String previsao;
    private double valor;
    private String palpite;

    public Aposta(Usuario usuario, Evento evento, String palpite, double valor) {
        this.usuario = usuario;
        this.evento = evento;
        this.palpite = palpite;
        this.valor = valor;

    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Evento getEvento() {
         return evento;
    }

    public String getPrevisao() {
        return previsao;
    }

    public double getValor() {
        return valor;
    }

    public String getPalpite() {

        return palpite;

    }

}
