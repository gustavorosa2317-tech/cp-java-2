import java.util.ArrayList;
import java.util.Scanner;

class Tarefa {
    public int id;
    public String titulo;
    public boolean concluida;

    public Tarefa(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.concluida = false;
    }

    public void marcarConcluida() {
        this.concluida = true;
    }

    public void desmarcarConcluida() {
        this.concluida = false;
    }
}

public class TodoListApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Tarefa> tarefas = new ArrayList<>();
        int proximoId = 1;
        boolean rodando = true;

        while (rodando) {
            System.out.println("\n===== TODO List =====");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Desmarcar tarefa");
            System.out.println("5. Remover tarefa");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Digite o título da tarefa: ");
                    String titulo = scanner.nextLine().trim();
                    if (titulo.isEmpty()) {
                        System.out.println("Erro: título não pode ser vazio.");
                    } else {
                        tarefas.add(new Tarefa(proximoId++, titulo));
                        System.out.println("Tarefa adicionada com sucesso!");
                    }
                    break;

                case "2":
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("\nTarefas:");
                        for (Tarefa t : tarefas) {
                            String status = t.concluida ? "[X]" : "[ ]";
                            System.out.println(t.id + " - " + status + " " + t.titulo);
                        }
                    }
                    break;

                case "3":
                    System.out.print("Digite o ID da tarefa para marcar como concluída: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Tarefa tarefa = buscarTarefaPorId(tarefas, id);
                        if (tarefa != null) {
                            tarefa.marcarConcluida();
                            System.out.println("Tarefa marcada como concluída!");
                        } else {
                            System.out.println("Erro: tarefa com ID " + id + " não encontrada.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: ID inválido.");
                    }
                    break;

                case "4":
                    System.out.print("Digite o ID da tarefa para desmarcar: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Tarefa tarefa = buscarTarefaPorId(tarefas, id);
                        if (tarefa != null) {
                            tarefa.desmarcarConcluida();
                            System.out.println("Tarefa desmarcada!");
                        } else {
                            System.out.println("Erro: tarefa com ID " + id + " não encontrada.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: ID inválido.");
                    }
                    break;

                case "5":
                    System.out.print("Digite o ID da tarefa para remover: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Tarefa tarefa = buscarTarefaPorId(tarefas, id);
                        if (tarefa != null) {
                            tarefas.remove(tarefa);
                            System.out.println("Tarefa removida!");
                        } else {
                            System.out.println("Erro: tarefa com ID " + id + " não encontrada.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: ID inválido.");
                    }
                    break;

                case "6":
                    rodando = false;
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Digite um número entre 1 e 6.");
            }
        }

        scanner.close();
    }

    // Método auxiliar para buscar tarefa por ID
    public static Tarefa buscarTarefaPorId(ArrayList<Tarefa> tarefas, int id) {
        for (Tarefa t : tarefas) {
            if (t.id == id) {
                return t;
            }
        }
        return null;
    }
}