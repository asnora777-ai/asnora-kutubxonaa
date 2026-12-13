import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class KutubxonaOyna {
    static final int MAX = 100;
    static String[] nomlar = new String[MAX];
    static String[] mualliflar = new String[MAX];
    static int soni = 0;

    static DefaultTableModel jadval = new DefaultTableModel(
            new String[]{"Kitob nomi", "Muallif", "Belgilar", "So'zlar"}, 0) {
        @Override
        public boolean isCellEditable(int qator, int ustun) {
            return false;
        }
    };

    static void qoshish(String nom, String muallif) {
        nomlar[soni] = nom;
        mualliflar[soni] = muallif;
        soni++;
    }

    static String kichik(String matn) {
        return matn.trim().toLowerCase().replaceAll("[’‘ʻʼ`]", "'");
    }

    static void qatorQoshish(int i) {
        int sozlar = nomlar[i].split("\\s+").length;
        jadval.addRow(new Object[]{nomlar[i], mualliflar[i], nomlar[i].length(), sozlar});
    }

    static void korsatish() {
        jadval.setRowCount(0);
        for (int i = 0; i < soni; i++) {
            qatorQoshish(i);
        }
    }

    // Chiziqli qidiruv
    static void qidirish(String[] massiv, String soz) {
        jadval.setRowCount(0);
        for (int i = 0; i < soni; i++) {
            if (kichik(massiv[i]).contains(kichik(soz))) {
                qatorQoshish(i);
            }
        }
    }

    // Pufakcha usulida saralash
    static void saralash() {
        for (int i = 0; i < soni - 1; i++) {
            for (int j = 0; j < soni - 1 - i; j++) {
                if (kichik(nomlar[j]).compareTo(kichik(nomlar[j + 1])) > 0) {
                    String t = nomlar[j];
                    nomlar[j] = nomlar[j + 1];
                    nomlar[j + 1] = t;

                    t = mualliflar[j];
                    mualliflar[j] = mualliflar[j + 1];
                    mualliflar[j + 1] = t;
                }
            }
        }
    }

    static JButton tugma(String matn) {
        JButton b = new JButton(matn);
        b.setBackground(new Color(33, 97, 140));
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        return b;
    }

    static void oynaYaratish() {
        JFrame oyna = new JFrame("Kutubxona qidiruv tizimi");

        JTextField nomMaydoni = new JTextField(15);
        JTextField muallifMaydoni = new JTextField(15);

        JPanel yuqori = new JPanel();
        yuqori.add(new JLabel("Kitob nomi:"));
        yuqori.add(nomMaydoni);
        yuqori.add(new JLabel("Muallif:"));
        yuqori.add(muallifMaydoni);

        JButton qoshishT = tugma("Qo'shish");
        JButton nomT = tugma("Nom bo'yicha qidirish");
        JButton muallifT = tugma("Muallif bo'yicha qidirish");
        JButton saralashT = tugma("Saralash");
        JButton hammasiT = tugma("Barchasi");

        JPanel pastki = new JPanel();
        pastki.add(qoshishT);
        pastki.add(nomT);
        pastki.add(muallifT);
        pastki.add(saralashT);
        pastki.add(hammasiT);

        qoshishT.addActionListener(e -> {
            String nom = nomMaydoni.getText().trim();
            String muallif = muallifMaydoni.getText().trim();
            if (nom.isEmpty() || muallif.isEmpty() || soni >= MAX) {
                JOptionPane.showMessageDialog(oyna, "Ikkala maydonni to'ldiring (ko'pi bilan 100 ta kitob).");
                return;
            }
            qoshish(nom, muallif);
            nomMaydoni.setText("");
            muallifMaydoni.setText("");
            korsatish();
        });
        nomT.addActionListener(e -> qidirish(nomlar, nomMaydoni.getText()));
        muallifT.addActionListener(e -> qidirish(mualliflar, muallifMaydoni.getText()));
        saralashT.addActionListener(e -> {
            saralash();
            korsatish();
        });
        hammasiT.addActionListener(e -> korsatish());

        JTable table = new JTable(jadval);
        table.setRowHeight(26);

        oyna.add(yuqori, BorderLayout.NORTH);
        oyna.add(new JScrollPane(table), BorderLayout.CENTER);
        oyna.add(pastki, BorderLayout.SOUTH);
        oyna.setSize(800, 450);
        oyna.setLocationRelativeTo(null);
        oyna.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        oyna.setVisible(true);
    }

    public static void main(String[] args) {
        qoshish("O'tkan kunlar", "Abdulla Qodiriy");
        qoshish("Mehrobdan chayon", "Abdulla Qodiriy");
        qoshish("Kecha va kunduz", "Cho'lpon");
        qoshish("Sarob", "Abdulla Qahhor");
        qoshish("Shum bola", "G'afur G'ulom");
        korsatish();
        SwingUtilities.invokeLater(() -> oynaYaratish());
    }
}
