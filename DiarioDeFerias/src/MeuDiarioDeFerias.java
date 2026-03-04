import java.util.ArrayList;
import java.util.List;

public class MeuDiarioDeFerias {

    private List<AtividadeDeFerias> atividades;

    public MeuDiarioDeFerias() {
        atividades = new ArrayList<>();
    }

    public void adicionarAtividade(AtividadeDeFerias atividade) {
        atividades.add(atividade);
    }

    public List<AtividadeDeFerias> listarAtividades() {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("O diário está vazio.");
        }
        return atividades;
    }

    public List<AtividadeDeFerias> pesquisarPorTag(String tag) {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("O diário está vazio.");
        }

        List<AtividadeDeFerias> resultado = new ArrayList<>();

        for (AtividadeDeFerias a : atividades) {
            if (a.getTag().equalsIgnoreCase(tag)) {
                resultado.add(a);
            }
        }

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma atividade encontrada para essa tag.");
        }

        return resultado;
    }

    public List<AtividadeDeFerias> listarOrdenadoPorNota() {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("O diário está vazio.");
        }

        // Criando uma cópia da lista para não alterar a original
        List<AtividadeDeFerias> copia = new ArrayList<>(atividades);

        // Ordenação manual (Bubble Sort decrescente)
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getNota() < copia.get(j + 1).getNota()) {
                    AtividadeDeFerias temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }

        return copia;
    }
}
