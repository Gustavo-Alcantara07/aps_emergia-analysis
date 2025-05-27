package view.screens;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.miginfocom.swing.MigLayout;

public class TelaMetodologia extends JPanel {
    private final Image bg;

    public TelaMetodologia() {
        bg = new ImageIcon(
                Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Farm_Image.jpg"))
        ).getImage();

        setLayout(new MigLayout("fill,insets 20",
                "[grow]",
                "[pref][5!][pref!][pref!][pref!][grow]"));
        setOpaque(false);

        JLabel lblTitulo = new JLabel("METODOLOGIA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 36));
        lblTitulo.setForeground(Color.WHITE);
        add(lblTitulo, "growx, wrap");

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(194,145,58));
        sep.setBackground(new Color(194,145,58));
        add(sep, "growx, wrap");

        JPanel blocks = new JPanel(new MigLayout("gap 20, wrap 3", "[33%][33%][33%]", ""));
        blocks.setOpaque(false);

        String[] paras = {
                "A metodologia emergética, concebida por Howard T. Odum (1996), fundamenta-se na quantificação da emergia total — direta e indireta — requerida para a produção de bens ou serviços, expressa em joules equivalentes solares (seJ).",
                "No contexto da produção de grãos, o processo envolve elaboração de diagramas ecossistêmicos, construção de tabelas com transformidades específicas, cálculo da emergia total e análise dos indicadores emergéticos (EYR, ELR, EIR).",
                "O cálculo considera insumos renováveis (sol, chuva), não-renováveis (fertilizantes, combustíveis fósseis) e econômicos (mão de obra, maquinário). Cada insumo é quantificado e multiplicado pela sua transformidade para obter a emergia associada."
        };

        List<JPanel> cards = new ArrayList<>();
        for (String p : paras) {
            JEditorPane pane = new JEditorPane("text/html",
                    "<html><body style='text-align:center; font-family:SansSerif; font-size:14px; color:white;'>"
                            + p +
                            "</body></html>"
            );
            pane.setEditable(false);
            pane.setOpaque(false);

            JPanel card = new JPanel(new BorderLayout());
            card.setOpaque(true);
            card.setBackground(Color.BLACK);
            card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
            card.add(pane, BorderLayout.CENTER);

            cards.add(card);
            blocks.add(card, "grow, push");
        }

        int alturaMax = cards.stream()
                .mapToInt(c -> c.getPreferredSize().height)
                .max()
                .orElse(0);
        int alturaMin = Math.max(alturaMax, 250);
        for (JPanel c : cards) {
            Dimension d = c.getPreferredSize();
            c.setPreferredSize(new Dimension(d.width, alturaMin));
        }

        add(blocks, "growx, wrap");

        // ÍNDICES EMERGÉTICOS
        String htmlIndices = """
            <html><body style='font-family:SansSerif; font-size:14px; color:white;'>
            <h2>Índices Emergéticos</h2>
            <ul>
              <li><b>TR (Transformidade):</b> Y/Ep — emergia solar por joule de recurso.</li>
              <li><b>%R (Renovabilidade):</b> (R/Y)×100 — % de emergia renovável no total.</li>
              <li><b>EIR (Investimento):</b> F/(R+N) — dependência de insumos econômicos.</li>
              <li><b>EYR (Rendimento):</b> Y/F — retorno emergético sobre insumos externos.</li>
              <li><b>ELR (Carga):</b> (F+N)/R — pressão ambiental sobre recursos locais.</li>
              <li><b>EER (Intercâmbio):</b> Y/(moeda×sej/moeda) — equilíbrio emergia-moeda em transações econômicas.</li>
            </ul>
            <p>Estes índices permitem comparar sistemas, identificar gargalos e orientar práticas sustentáveis.</p>
            </body></html>
            """;

        JEditorPane paneIndices = new JEditorPane("text/html", htmlIndices);
        paneIndices.setEditable(false);
        paneIndices.setOpaque(false);
        add(paneIndices, "growx, wrap");

        // ETAPAS DA METODOLOGIA
        String htmlEtapas = """
            <html><body style='font-family:SansSerif; font-size:14px; color:white;'>
            <h2>Etapas da Metodologia Emergética</h2>
            <ol>
              <li><b>Delimitação do sistema:</b> definição de área e fronteiras (ha·ano).</li>
              <li><b>Fluxos de entrada:</b>
                <ul>
                  <li>R (Renováveis): sol, chuva, vento.</li>
                  <li>N (Não-renováveis locais): solo, água.</li>
                  <li>F (Econômicos): fertilizantes, diesel, mão de obra e máquinas.</li>
                </ul>
              </li>
              <li><b>Coleta de dados:</b> quantidade anual de cada insumo.</li>
              <li><b>Aplicação de transformidades:</b> quantidade × coeficiente (seJ/un).</li>
              <li><b>Cálculo da emergia total (Y):</b> soma de todas as emergias parciais.</li>
              <li><b>Análise de indicadores:</b> TR, %R, EIR, EYR, ELR e ESI (EYR/ELR).</li>
            </ol>
            <p>Integração de termodinâmica, ecologia de sistemas e ecologia emergética.</p>
            </body></html>
            """;

        JEditorPane paneEtapas = new JEditorPane("text/html", htmlEtapas);
        paneEtapas.setEditable(false);
        paneEtapas.setOpaque(false);
        add(paneEtapas, "growx, wrap");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        // overlay escuro
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(0,0,0,150));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}