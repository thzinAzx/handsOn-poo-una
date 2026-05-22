import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("=== ATIVIDADE 1 ===");

        ArrayList<String> compras = new ArrayList<>();

        compras.add("Arroz");
        compras.add("Feijão");
        compras.add("Leite");
        compras.add("Pão");
        compras.add("Café");

        for (String produto : compras) {
            System.out.println(produto);
        }

        System.out.println("Total de produtos: " + compras.size());

        System.out.println("\n=== ATIVIDADE 2 ===");

        ArrayList<Double> notas = new ArrayList<>();

        notas.add(7.5);
        notas.add(8.0);
        notas.add(6.5);
        notas.add(9.0);

        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        double media = soma / notas.size();

        System.out.println("Média: " + media);

        if (media >= 7) {
            System.out.println("Turma aprovada");
        } else {
            System.out.println("Turma reprovada");
        }

        System.out.println("\n=== ATIVIDADE 3 ===");

        HashSet<String> alunos = new HashSet<>();

        alunos.add("Carlos");
        alunos.add("Ana");
        alunos.add("Pedro");
        alunos.add("Carlos");
        alunos.add("Ana");

        System.out.println("Alunos presentes:");

        for (String aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.println("Quantidade: " + alunos.size());

        System.out.println("\n=== ATIVIDADE 4 ===");

        HashMap<Integer, String> mapaAlunos = new HashMap<>();

        mapaAlunos.put(1, "João");
        mapaAlunos.put(2, "Maria");
        mapaAlunos.put(3, "Lucas");

        System.out.println("Aluno matrícula 2: "
                + mapaAlunos.get(2));

        mapaAlunos.remove(3);

        System.out.println("Alunos cadastrados:");

        for (Integer matricula : mapaAlunos.keySet()) {

            System.out.println(
                    matricula + " - "
                            + mapaAlunos.get(matricula));
        }

        System.out.println("\n=== ATIVIDADE 5 ===");

        Queue<String> fila = new LinkedList<>();

        fila.add("Cliente 1");
        fila.add("Cliente 2");
        fila.add("Cliente 3");
        fila.add("Cliente 4");
        fila.add("Cliente 5");

        System.out.println("Próximo: " + fila.peek());

        fila.poll();
        fila.poll();

        System.out.println("Fila atualizada:");

        for (String cliente : fila) {
            System.out.println(cliente);
        }

        System.out.println("\n=== ATIVIDADE 6 ===");

        ArrayList<Livro> livros = new ArrayList<>();

        livros.add(new Livro(1, "Java Básico",
                "Carlos", true));

        livros.add(new Livro(2, "POO",
                "Ana", true));

        System.out.println("Livros:");

        for (Livro livro : livros) {

            System.out.println(
                    livro.codigo + " - "
                            + livro.titulo + " - "
                            + livro.autor + " - "
                            + livro.disponivel);
        }

        // emprestar livro
        if (livros.get(0).disponivel) {
            livros.get(0).disponivel = false;
            System.out.println("Livro emprestado");
        }

        // devolver livro
        livros.get(0).disponivel = true;
        System.out.println("Livro devolvido");

        System.out.println("\n=== ATIVIDADE 7 ===");

        ArrayList<Pedido> pedidos = new ArrayList<>();

        pedidos.add(new Pedido(1,
                "Marcos",
                "Hambúrguer",
                25.0,
                "PENDENTE"));

        pedidos.add(new Pedido(2,
                "Fernanda",
                "Pizza",
                50.0,
                "PREPARANDO"));

        System.out.println("Pedidos:");

        double total = 0;

        for (Pedido pedido : pedidos) {

            System.out.println(
                    pedido.numero + " - "
                            + pedido.cliente + " - "
                            + pedido.item + " - "
                            + pedido.valor + " - "
                            + pedido.status);

            total += pedido.valor;
        }

        System.out.println("Valor total: " + total);

        // atualizar status
        pedidos.get(0).status = "FINALIZADO";

        System.out.println("Status atualizado:");
        System.out.println(
                pedidos.get(0).numero + " - "
                        + pedidos.get(0).status);
    }
}

class Livro {

    int codigo;
    String titulo;
    String autor;
    boolean disponivel;

    public Livro(int codigo,
            String titulo,
            String autor,
            boolean disponivel) {

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;
    }
}

class Pedido {

    int numero;
    String cliente;
    String item;
    double valor;
    String status;

    public Pedido(int numero,
            String cliente,
            String item,
            double valor,
            String status) {

        this.numero = numero;
        this.cliente = cliente;
        this.item = item;
        this.valor = valor;
        this.status = status;
    }
}
