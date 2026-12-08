// Jefferson Nascimento
package br.edu.ifsp.academia;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TelaCadastro extends JFrame {

    private JLabel lblNome = new JLabel("Nome:");
    private JLabel lblIdade = new JLabel("Idade:");
    private JLabel lblPeso = new JLabel("Peso:");
    private JLabel lblAltura = new JLabel("Altura:");
    private JLabel lblObjetivo = new JLabel("Objetivo:");

    private JTextField txtNome = new JTextField(20);
    private JTextField txtIdade = new JTextField(20);
    private JTextField txtPeso = new JTextField(20);
    private JTextField txtAltura = new JTextField(20);
    private JTextField txtObjetivo = new JTextField(20);

    private JButton btnIncluir = new JButton("Incluir");
    private JButton btnLimpar = new JButton("Limpar");
    private JButton btnApresentaDados = new JButton("Apresenta Dados");
    private JButton btnSair = new JButton("Sair");

    public TelaCadastro() {
        setTitle("Cadastro de Aluno de Academia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblNome, gbc);
        gbc.gridx = 1;
        add(txtNome, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblIdade, gbc);
        gbc.gridx = 1;
        add(txtIdade, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblPeso, gbc);
        gbc.gridx = 1;
        add(txtPeso, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(lblAltura, gbc);
        gbc.gridx = 1;
        add(txtAltura, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(lblObjetivo, gbc);
        gbc.gridx = 1;
        add(txtObjetivo, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(painelBotoes, gbc);

        btnIncluir.addActionListener(e -> incluir());
        btnLimpar.addActionListener(e -> limpar());
        btnApresentaDados.addActionListener(e -> apresentarDados());
        btnSair.addActionListener(e -> sair());

        pack();
        setLocationRelativeTo(null);
    }

    private void incluir() {
        try {
            Aluno aluno = new Aluno();
            aluno.setNome(txtNome.getText());
            aluno.setIdade(Integer.parseInt(txtIdade.getText()));
            aluno.setPeso(Float.parseFloat(txtPeso.getText()));
            aluno.setAltura(Float.parseFloat(txtAltura.getText()));
            aluno.setObjetivo(txtObjetivo.getText());

            AlunoDAO dao = new AlunoDAO();
            dao.inserir(aluno);

            JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + e.getMessage());
        }
    }

    private void limpar() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
    }

    private void apresentarDados() {
        try {
            String nome = txtNome.getText();
            int idade = Integer.parseInt(txtIdade.getText());
            float peso = Float.parseFloat(txtPeso.getText());
            float altura = Float.parseFloat(txtAltura.getText());
            String objetivo = txtObjetivo.getText();

            String json = "{\"nome\":\"" + nome + "\","
                    + "\"idade\":" + idade + ","
                    + "\"peso\":" + peso + ","
                    + "\"altura\":" + altura + ","
                    + "\"objetivo\":\"" + objetivo + "\"}";

            JOptionPane.showMessageDialog(this, json);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao gerar o JSON: " + e.getMessage());
        }
    }

    private void sair() {
        dispose();
        System.exit(0);
    }

    public static void main(String[] args) {
        new TelaCadastro().setVisible(true);
    }
}
