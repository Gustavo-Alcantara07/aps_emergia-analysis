package view.screens;

import model.Usuario;
import model.UsuarioParaBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class TelaCadastro extends JFrame {

    private JTextField txtNome;
    private JTextField txtCpfCnpj;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JPasswordField txtSenha;

    public TelaCadastro() {
        setTitle("Cadastro - Emergia");
        setSize(1920, 1080);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Login_Page.jpg")));
        JLabel background = new JLabel(bgIcon);
        background.setBounds(0, 0, 1920, 1080);
        background.setLayout(null);

        JPanel registerPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 150));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        registerPanel.setOpaque(false);
        registerPanel.setBounds(100, 160, 600, 700);

        JLabel title = new JLabel("CADASTRO", SwingConstants.CENTER);
        title.setBounds(0, 30, 600, 40);
        title.setFont(new Font("Dialog", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        registerPanel.add(title);

        int y = 100;
        int espacamento = 70;

        txtNome = criarCampoTexto("Nome/Responsável", y, registerPanel);
        y += espacamento;
        txtCpfCnpj = criarCampoTexto("CPF/CNPJ", y, registerPanel);
        y += espacamento;
        txtTelefone = criarCampoTexto("Telefone", y, registerPanel);
        y += espacamento;
        txtEmail = criarCampoTexto("E-mail", y, registerPanel);
        y += espacamento;
        txtSenha = criarCampoSenha("Senha", y, registerPanel);
        y += espacamento;

        JButton cadastrarButton = new JButton("CADASTRAR");
        cadastrarButton.setBounds(210, y + 30, 180, 40);
        cadastrarButton.setFont(new Font("Dialog", Font.BOLD, 18));
        cadastrarButton.setFocusPainted(false);
        registerPanel.add(cadastrarButton);

        JButton voltarButton = new JButton("VOLTAR");
        voltarButton.setBounds(210, y + 80, 180, 40);
        voltarButton.setFont(new Font("Dialog", Font.BOLD, 18));
        voltarButton.setFocusPainted(false);
        voltarButton.addActionListener(e -> {
            dispose();
            new TelaLogin().setVisible(true);
        });
        registerPanel.add(voltarButton);

        cadastrarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText();
                String email = txtEmail.getText();
                String cpfCnpj = txtCpfCnpj.getText();
                String telefone = txtTelefone.getText();
                String senha = new String(txtSenha.getPassword());

                // Aqui, passamos a senha pura (sem criptografia)
                Usuario novoUsuario = new Usuario(nome, cpfCnpj, telefone, email, senha);

                boolean sucesso = UsuarioParaBD.cadastrar(novoUsuario);

                if (sucesso) {
                    JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
                    dispose();
                    new TelaLogin().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro: CPF ou e-mail já cadastrado.");
                }
            }
        });

        background.add(registerPanel);
        setContentPane(background);
    }

    private JTextField criarCampoTexto(String rotulo, int y, JPanel panel) {
        JLabel label = new JLabel(rotulo, SwingConstants.CENTER);
        label.setBounds(70, y, 460, 25);
        label.setFont(new Font("Dialog", Font.BOLD, 16));
        label.setForeground(Color.WHITE);
        panel.add(label);

        JTextField campo = new JTextField();
        campo.setBounds(70, y + 30, 460, 40);
        campo.setFont(new Font("Dialog", Font.PLAIN, 16));
        panel.add(campo);
        return campo;
    }

    private JPasswordField criarCampoSenha(String rotulo, int y, JPanel panel) {
        JLabel label = new JLabel(rotulo, SwingConstants.CENTER);
        label.setBounds(70, y, 460, 25);
        label.setFont(new Font("Dialog", Font.BOLD, 16));
        label.setForeground(Color.WHITE);
        panel.add(label);

        JPasswordField campo = new JPasswordField();
        campo.setBounds(70, y + 30, 460, 40);
        campo.setFont(new Font("Dialog", Font.PLAIN, 16));
        panel.add(campo);
        return campo;
    }
}
