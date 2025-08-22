import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class Tarefas extends JFrame {
    private ArrayList<String> tarefas;
    private JTextArea areaTarefas;
    private JTextField campoTarefa;
    private JLabel labelQuantidade;

    public Tarefas() {
        tarefas = new ArrayList<>();

        setTitle("---Lista de Tarefas---");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(painel);

       
        campoTarefa = new JTextField();
        campoTarefa.setFont(new Font("Arial", Font.PLAIN, 14));
        campoTarefa.setForeground(Color.black);
        campoTarefa.setBackground(Color.WHITE);
        campoTarefa.setBorder(BorderFactory.createTitledBorder("NOVA TAREFA: "));
        painel.add(campoTarefa, BorderLayout.NORTH);

     
        areaTarefas = new JTextArea();
        areaTarefas.setEditable(false);
        areaTarefas.setFont(new Font("Arial", Font.PLAIN, 14));
        areaTarefas.setForeground(Color.black);
        areaTarefas.setBackground(Color.WHITE);
        areaTarefas.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        
        JPanel painelCentral = new JPanel(new BorderLayout());
        painelCentral.add(new JScrollPane(areaTarefas), BorderLayout.CENTER);

        labelQuantidade = new JLabel("Quantidade de tarefas: 0");
        labelQuantidade.setFont(new Font("Arial", Font.PLAIN, 14));
        labelQuantidade.setForeground(Color.BLACK);
        labelQuantidade.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        painelCentral.add(labelQuantidade, BorderLayout.SOUTH);

        painel.add(painelCentral, BorderLayout.CENTER);

        
        JPanel painelBotoes = new JPanel(new GridLayout(2, 4, 5, 5));
        painelBotoes.setBackground(Color.WHITE);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        JButton btnAdicionar = criarBotao("ADICIONAR");
        JButton btnEditar = criarBotao("EDITAR");
        JButton btnRemover = criarBotao("REMOVER");
        JButton btnLimpar = criarBotao("LIMPAR");
        JButton btnOrdenar = criarBotao("ORDENAR");
        JButton btnExcluirTudo = criarBotao("EXCLUIR TUDO");

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnOrdenar);
        painelBotoes.add(btnExcluirTudo);

      
        btnAdicionar.addActionListener(e -> adicionarTarefa());
        btnEditar.addActionListener(e -> editarTarefa());
        btnRemover.addActionListener(e -> removerTarefa());
        btnLimpar.addActionListener(e -> limparTarefas());
        btnOrdenar.addActionListener(e -> ordenarTarefas());
        btnExcluirTudo.addActionListener(e -> excluirTodaBase());
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 15));
        botao.setForeground(Color.black);
        botao.setBackground(Color.pink);
        botao.setFocusPainted(false);
        return botao;
    }

    private void adicionarTarefa() {
        String tarefa = campoTarefa.getText().trim();
        if (!tarefa.isEmpty()) {
            tarefas.add(tarefa);
            campoTarefa.setText("");
            listarTarefas();
        }
    }

    private void editarTarefa() {
        String tarefaAntiga = JOptionPane.showInputDialog("Digite a tarefa que deseja alterar:");
        if (tarefas.contains(tarefaAntiga)) {
            String novaTarefa = JOptionPane.showInputDialog("Digite a nova tarefa:");
            if (novaTarefa != null && !novaTarefa.trim().isEmpty()) {
                tarefas.set(tarefas.indexOf(tarefaAntiga), novaTarefa.trim());
                listarTarefas();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Tarefa não encontrada!");
        }
    }

    private void removerTarefa() {
        String tarefa = JOptionPane.showInputDialog("Digite a tarefa que deseja remover:");
        if (tarefas.remove(tarefa)) {
            listarTarefas();
        } else {
            JOptionPane.showMessageDialog(this, "Tarefa não encontrada!");
        }
    }

    private void listarTarefas() {
        areaTarefas.setText("");
        for (String t : tarefas) {
            areaTarefas.append(" # " + t + "\n");
        }
        labelQuantidade.setText("Quantidade de tarefas: " + tarefas.size());
    }

    private void limparTarefas() {
        tarefas.clear();
        listarTarefas();
    }

    private void ordenarTarefas() {
        Collections.sort(tarefas);
        listarTarefas();
    }

    private void excluirTodaBase() {
        int resposta = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir todas as tarefas?", 
            "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            tarefas.clear();
            listarTarefas();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Tarefas().setVisible(true));
    }
}



