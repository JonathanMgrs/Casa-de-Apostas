import java.util.*;

public class Ranking {
    public static void exibirRankingUsuarios(List<Usuario> usuarios) {
        System.out.println("===== RANKING DE USUÁRIOS POR GANHOS =====");
        usuarios.stream()
                .sorted((u1, u2) -> Double.compare(u2.getGanhosTotais(), u1.getGanhosTotais()))
                .forEach(u -> System.out.printf(
                    "%s, Ganhos: R$ %.2f, Saldo atual: R$ %.2f%n",
                    u.getNome(), u.getGanhosTotais(), u.getSaldo()
                ));
    }
}