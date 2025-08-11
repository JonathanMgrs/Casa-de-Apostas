public class Evento {

    private String nome;
    private boolean encerrado;
    private String resultadoCorreto;
    private String palpite;

    public Evento(String nome, String palpite) {
        this.nome = nome;
        this.encerrado = false;
        this.palpite = palpite;
    }

    public Evento(String nome) {

        this.nome = nome;

    }

    public String getNome() {
        return nome;
    }

    public void encerrar(String resultadoCorreto) {
        this.encerrado = true;
        this.resultadoCorreto = resultadoCorreto;
    }

    public boolean isEncerrado() {
          return encerrado;
    }

    public String getResultadoCorreto() {
        return resultadoCorreto;

    }

    public String getPalpite() {

        return palpite;
    }




}
