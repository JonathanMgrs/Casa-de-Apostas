import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Usuario> usuarios = new ArrayList<>();
        List<Evento> eventos = new ArrayList<>();
        Map<Evento, List<Aposta>> apostasPorEvento = new HashMap<>();

        boolean sair = false;

        while (!sair) {
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Criar Evento");
            System.out.println("3 - Fazer Aposta");
            System.out.println("4 - Encerrar Evento");
            System.out.println("5 - Exibir Ranking");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do usuário: ");
                    String nome = sc.nextLine();
                    usuarios.add(new Usuario(nome, 100));
                    System.out.println("Usuário cadastrado com R$100,00 de saldo.");
                    break;

                case 2:
                    System.out.print("Nome do evento: ");
                    String nomeEvento = sc.nextLine();
                    Evento evento = new Evento(nomeEvento);
                    eventos.add(evento);
                    apostasPorEvento.put(evento, new ArrayList<>());
                    break;

                case 3:
                    if (eventos.isEmpty()) {
                        System.out.println("Nenhum evento cadastrado.");
                        break;
                    }
                    if (usuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                        break;
                    }

                    for (int i = 0; i < eventos.size(); i++)
                        System.out.println(i + " - " + eventos.get(i).getNome());

                    System.out.print("Escolha o evento: ");
                    int indiceEvento = sc.nextInt();
                    sc.nextLine();
                    if (indiceEvento < 0 || indiceEvento >= eventos.size()) {
                        System.out.println("Evento inválido.");
                        break;
                    }
                    Evento eventoSelecionado = eventos.get(indiceEvento);

                    for (int i = 0; i < usuarios.size(); i++) {
                        Usuario u = usuarios.get(i);
                        System.out.printf("%d - %s (Saldo: R$%.2f)%n", i, u.getNome(), u.getSaldo());
                    }

                    System.out.print("Escolha o usuário: ");
                    int indiceUsuario = sc.nextInt();
                    sc.nextLine();
                    if (indiceUsuario < 0 || indiceUsuario >= usuarios.size()) {
                        System.out.println("Usuário inválido.");
                        break;
                    }

                    Usuario usuarioSelecionado = usuarios.get(indiceUsuario);
                    System.out.print("Valor da aposta: R$");
                    double valorAposta = sc.nextDouble();
                    sc.nextLine();
                    if (valorAposta > usuarioSelecionado.getSaldo()) {
                        System.out.println("Saldo insuficiente.");
                        break;
                    }

                    System.out.print("Seu palpite: ");
                    String palpite = sc.nextLine();

                    Aposta novaAposta = new Aposta(usuarioSelecionado, eventoSelecionado, palpite, valorAposta);
                    usuarioSelecionado.descontarAposta(valorAposta);
                    apostasPorEvento.get(eventoSelecionado).add(novaAposta);
                    System.out.println("Aposta registrada com sucesso.");
                    break;

                case 4:
                    if (eventos.isEmpty()) {
                        System.out.println("Nenhum evento cadastrado.");
                        break;
                    }

                    for (int i = 0; i < eventos.size(); i++)
                        System.out.println(i + " - " + eventos.get(i).getNome());

                    System.out.print("Escolha o evento para encerrar: ");
                    int indiceEventoEncerrar = sc.nextInt();
                    sc.nextLine();
                    if (indiceEventoEncerrar < 0 || indiceEventoEncerrar >= eventos.size()) {
                        System.out.println("Evento inválido.");
                        break;
                    }

                    Evento eventoEncerrar = eventos.get(indiceEventoEncerrar);
                    System.out.print("Informe o resultado correto: ");
                    String resultadoCorreto = sc.nextLine();
                    eventoEncerrar.encerrar(resultadoCorreto);

                    List<Aposta> apostas = apostasPorEvento.get(eventoEncerrar);
                    for (Aposta aposta : apostas) {
                        if (aposta.getPalpite().equalsIgnoreCase(resultadoCorreto)) {
                            Usuario usuario = aposta.getUsuario();
                            double premio = aposta.getValor() * 2;
                            double lucro = premio - aposta.getValor();
                            usuario.creditarSaldo(premio);
                            usuario.adicionarGanhos(lucro);
                        }
                    }
                    System.out.println("Evento encerrado e apostas avaliadas.");
                    break;

                case 5:
                    Ranking.exibirRankingUsuarios(usuarios);
                    break;

                case 6:
                    sair = true;
                    break;
            }
        }
        sc.close();
    }
}