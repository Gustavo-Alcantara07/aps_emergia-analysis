package view.screens;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import net.miginfocom.swing.MigLayout;

public class TelaInicio extends JPanel {
    private final Image backgroundImage;

    public TelaInicio() {
        backgroundImage = new ImageIcon(
                Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Farm_Image.jpg"))
        ).getImage();

        setLayout(new MigLayout("fill, insets 20", "[grow]", "[pref][5!][grow]"));
        setOpaque(false);

        JLabel lblTitulo = new JLabel("APS EMERGIA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 36));
        lblTitulo.setForeground(Color.WHITE);
        add(lblTitulo, "growx, wrap");

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(194, 145, 58));
        add(sep, "growx, wrap");

        String htmlPromo = """
            <html>
              <body style='text-align:justify; font-family:SansSerif; font-size:18px; color:white; max-width:800px; margin:0 auto;'>
                <h1>Bem-vindo ao Trabalho da APS</h1>
                <p style='font-size:20px; margin-bottom:10px;'>Indicadores Emergéticos na Agricultura de Grãos</p>
                <p>Este projeto avalia a sustentabilidade da produção de soja, milho e trigo usando a emergia.</p>

                <h2 style='font-size:20px; margin-top:20px;'>O que é a emergia?</h2>
                <p>A emergia converte insumos em joules solares equivalentes, permitindo avaliar energia direta e indireta.</p>

                <h2 style='font-size:20px; margin-top:20px;'>Metodologia</h2>
                <p>Definimos fronteiras, quantificamos insumos renováveis, não renováveis e econômicos, aplicamos transformidades e calculamos indicadores de eficiência e impacto.</p>

                <h2 style='font-size:20px; margin-top:20px;'>Principais resultados</h2>
                <p>Os indicadores mostram dependência de insumos externos e indicam práticas para aumentar renovabilidade e reduzir energia fóssil.</p>

                <h2 style='font-size:20px; margin-top:20px;'>Conclusão</h2>
                <p>Esta análise oferece dados para agricultores e gestores formularem práticas mais eficientes e sustentáveis.</p>

                <p style='font-size:20px; font-weight:bold; margin-top:30px;'>Vamos ao projeto!</p>
              </body>
            </html>
            """;

        JEditorPane editor = new JEditorPane("text/html", htmlPromo);
        editor.setEditable(false);
        editor.setOpaque(false);
        editor.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);

        JScrollPane scroll = new JScrollPane(
                editor,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, "grow, push");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}
