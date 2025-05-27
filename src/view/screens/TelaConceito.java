package view.screens;

import javax.swing.*;
import java.awt.*;
import net.miginfocom.swing.MigLayout;
import java.util.Objects;

public class TelaConceito extends JPanel {
    private final Image backgroundImage;

    public TelaConceito() {
        backgroundImage = new ImageIcon(
                Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Farm_Image.jpg"))
        ).getImage();

        setLayout(new MigLayout("fill, insets 40", "[grow,center]", "[grow]"));
        setOpaque(false);

        JLabel lblTitulo = new JLabel("CONCEITO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 32));
        lblTitulo.setForeground(Color.WHITE);
        add(lblTitulo, "growx, wrap");

        String html = """
            <html><body style='text-align: center; font-family: SansSerif; font-size:16px; color:white;'>
            A emergia é um conceito desenvolvido por Howard T. Odum, tendo como objetivo representar
            uma métrica de sustentabilidade, ao contrário da energia convencional, ela leva em consideração
            todas as energias, seja ela direta ou indireta necessária para produzir um recurso, serviço ou bem,
            expressa em joule de energia solar (sej). A metodologia emérgética tem suas raízes na termodinâmica,
            na teoria geral de sistemas e na ecologia de sistemas.<br><br>

            <b>1.1 Fundamentos Teóricos</b><br>
            Odum, ao estudar os fluxos de energia em ecossistemas, destacou a importância de considerar diferentes
            fontes de energia, tais como solar, geotérmica, química e fóssil em uma base que leva em consideração
            tanto a quantidade quanto a qualidade de energia. Tal abordagem garante uma avaliação mais precisa da
            sustentabilidade dos sistemas produtivos.<br><br>

            <b>1.2 Importância na Agricultura</b><br>
            Na agricultura, a noção de emergia se torna útil, pois ela permite avaliar a dependência de recursos naturais
            e econômicos, ao considerar não apenas os fluxos de energia direta, mas também os insumos diretos e os serviços
            ecossistêmicos envolvidos. Oferecendo uma visão abrangente dos processos produtivos agrícolas, tornando-se
            essencial para identificar oportunidades de melhorias na eficiência e sustentabilidade do setor.<br><br>

            <b>1.3 Importância global</b><br>
            Em um contexto global, a emergia possibilita localizar os pontos onde há o “estrangulamento energético” e
            fundamentar a busca por tecnologias que promovam a racionalização do uso de energia. De acordo com a ONU,
            o setor agroalimentar é responsável por cerca de 30% do consumo total de energia mundial, grande parte
            proveniente de combustíveis fósseis; logo, é crucial a adoção de abordagens emergéticas para promover a
            sustentabilidade energética.
            </body></html>
            """;

        JEditorPane editor = new JEditorPane("text/html", html);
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
        scroll.setPreferredSize(new Dimension(800, 500));  // Garantir altura estável
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, "grow, push");

        // Forçar estabilização visual após construção
        SwingUtilities.invokeLater(() -> {
            revalidate();
            repaint();
        });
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
