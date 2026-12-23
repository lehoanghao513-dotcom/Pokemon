import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class KhungPokemon extends JPanel {
    private Pokemon pokemon;

    public KhungPokemon() {
        setPreferredSize(new Dimension(250, 280));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }

    public void hienThi(Pokemon pokemon) {
        this.pokemon = pokemon;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        int giua = getWidth() / 2;
        if (pokemon == null) {
            g2.setColor(Color.GRAY);
            veChuGiua(g2, "Chọn một Pokemon trong bảng", giua, 140);
            return;
        }

        // Thân, tai, mắt, miệng
        g2.setColor(layMauHe());
        g2.fillOval(giua - 55, 30, 35, 50);
        g2.fillOval(giua + 20, 30, 35, 50);
        g2.fillOval(giua - 65, 50, 130, 130);
        g2.setColor(Color.BLACK);
        g2.fillOval(giua - 35, 85, 14, 18);
        g2.fillOval(giua + 21, 85, 14, 18);
        g2.setStroke(new BasicStroke(3));
        g2.drawArc(giua - 12, 98, 24, 16, 200, 140);
        veBieuTuongHe(g2, giua, 122);

        // Tên, cấp và thanh máu
        g2.setColor(Color.BLACK);
        g2.setFont(getFont().deriveFont(Font.BOLD, 15f));
        veChuGiua(g2, pokemon.getTen() + "  Lv." + pokemon.getCapDo(), giua, 205);
        int rong = 180;
        int conLai = rong * pokemon.getMau() / pokemon.getMauToiDa();
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillRect(giua - rong / 2, 217, rong, 14);
        g2.setColor(conLai * 2 < rong ? Color.RED : new Color(60, 160, 70));
        g2.fillRect(giua - rong / 2, 217, conLai, 14);
        g2.setColor(Color.BLACK);
        g2.setFont(getFont().deriveFont(12f));
        veChuGiua(g2, "HP " + pokemon.getMau() + "/" + pokemon.getMauToiDa(),
                giua, 248);
        veChuGiua(g2, pokemon.layChiSoRieng(), giua, 266);
    }

    private Color layMauHe() {
        if (pokemon.getHe().equals(Pokemon.HE_NUOC)) {
            return new Color(110, 175, 235);
        } else if (pokemon.getHe().equals(Pokemon.HE_LUA)) {
            return new Color(245, 140, 70);
        } else if (pokemon.getHe().equals(Pokemon.HE_DIEN)) {
            return new Color(250, 215, 60);
        }
        return new Color(200, 180, 150);
    }

    private void veBieuTuongHe(Graphics2D g2, int x, int y) {
        if (pokemon.getHe().equals(Pokemon.HE_NUOC)) {
            g2.setColor(new Color(20, 80, 170));
            g2.fillPolygon(new int[]{x, x - 11, x + 11},
                    new int[]{y, y + 25, y + 25}, 3);
            g2.fillOval(x - 12, y + 17, 24, 24);
        } else if (pokemon.getHe().equals(Pokemon.HE_LUA)) {
            g2.setColor(new Color(190, 30, 20));
            g2.fillPolygon(
                    new int[]{x, x + 9, x + 14, x + 15, x + 7, x - 7,
                            x - 15, x - 13, x - 6},
                    new int[]{y, y + 14, y + 9, y + 29, y + 41, y + 41,
                            y + 29, y + 12, y + 17},
                    9);
        } else if (pokemon.getHe().equals(Pokemon.HE_DIEN)) {
            g2.setColor(new Color(150, 90, 0));
            g2.fillPolygon(
                    new int[]{x + 5, x - 13, x - 2, x - 7, x + 13, x + 2, x + 12},
                    new int[]{y, y + 23, y + 23, y + 42, y + 16, y + 16, y},
                    7);
        }
    }

    private void veChuGiua(Graphics2D g2, String chu, int giua, int y) {
        int rongChu = g2.getFontMetrics().stringWidth(chu);
        g2.drawString(chu, giua - rongChu / 2, y);
    }
}