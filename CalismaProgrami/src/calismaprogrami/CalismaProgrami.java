package calismaprogrami;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class CalismaProgrami extends JFrame {

    public CalismaProgrami() {
        setTitle("Elif Zümra'nın Çalışma Programı");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Ana Panel (Toz Pembe Arka Plan)
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Arka plan rengi (Toz Pembe)
                g2d.setColor(new Color(255, 218, 224));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Papatyaları çizdirme (Köşelere)
                drawDaisy(g2d, -30, -30); // Sol Üst
                drawDaisy(g2d, getWidth() - 70, -30); // Sağ Üst
                drawDaisy(g2d, -30, getHeight() - 70); // Sol Alt
                drawDaisy(g2d, getWidth() - 70, getHeight() - 70); // Sağ Alt
            }
        };
        
        // Başlık
        JLabel title = new JLabel("ELİF ZÜMRA'NIN ÇALIŞMA PROGRAMI", SwingConstants.CENTER);
        title.setFont(new Font("Comic Sans MS", Font.BOLD, 28));
        title.setForeground(new Color(100, 50, 100));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // Günlük Kutular Paneli
        JPanel boxesPanel = new JPanel(new GridLayout(1, 7, 15, 0));
        boxesPanel.setOpaque(false);
        boxesPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 50, 30));

        String[] gunler = {"Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"};
        Color kutuRengi = new Color(255, 255, 255, 200); // Yarı saydam beyaz

        for (String gun : gunler) {
            JPanel gunKutusu = new JPanel(new BorderLayout());
            gunKutusu.setBackground(kutuRengi);
            gunKutusu.setBorder(BorderFactory.createLineBorder(new Color(200, 150, 180), 2));
            
            JLabel gunEtiketi = new JLabel(gun, SwingConstants.CENTER);
            gunEtiketi.setFont(new Font("Arial", Font.BOLD, 14));
            
            JTextArea programAlani = new JTextArea();
            programAlani.setOpaque(false);
            programAlani.setFont(new Font("Arial", Font.PLAIN, 12));
            
            gunKutusu.add(gunEtiketi, BorderLayout.NORTH);
            gunKutusu.add(new JScrollPane(programAlani), BorderLayout.CENTER);
            
            boxesPanel.add(gunKutusu);
        }

        mainPanel.add(boxesPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    // Papatya Çizim Metodu
    private void drawDaisy(Graphics2D g2d, int x, int y) {
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 8; i++) { // Yapraklar
            g2d.rotate(Math.toRadians(45), x + 50, y + 50);
            g2d.fillOval(x + 35, y + 10, 30, 50);
        }
        g2d.setColor(Color.YELLOW); // Orta kısım
        g2d.fillOval(x + 35, y + 35, 30, 30);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalismaProgrami().setVisible(true));
    }
}