import java.util.*;
import java.util.stream.Collectors;

public class Agenda {
    private Map<String, Contato> contatosMap = new HashMap<>();
    private Set<Contato> contatosSet = new HashSet<>();

    public void adicionarContato(Contato contato) {
        if (contatosSet.add(contato)) {
            contatosMap.put(contato.getNome().toLowerCase(), contato);
            System.out.println("Contato adicionado com sucesso!");
        } else {
            System.out.println("Contato já existe!");
        }
    }

    public void removerContato(String nome) {
        Contato contato = contatosMap.remove(nome.toLowerCase());
        if (contato != null) {
            contatosSet.remove(contato);
            System.out.println("Contato removido.");
        } else {
            System.out.println("Contato não encontrado.");
        }
    }

    public Contato buscarContato(String nome) {
        return contatosMap.get(nome.toLowerCase());
    }

    public List<Contato> listarContatosOrdenadosPorNome() {
        return contatosSet.stream()
                .sorted(Comparator.comparing(Contato::getNome, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Contato> listarContatosOrdenadosPorData() {
        return contatosSet.stream()
                .sorted(Comparator.comparing(Contato::getDataCriacao))
                .collect(Collectors.toList());
    }

    public Map<Categoria, List<Contato>> agruparPorCategoria() {
        return contatosSet.stream()
                .collect(Collectors.groupingBy(Contato::getCategoria));
    }

    public boolean estaVazia() {
        return contatosSet.isEmpty();
    }
}
