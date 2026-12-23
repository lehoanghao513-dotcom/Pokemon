import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;

public class ViDuSwing extends JFrame {
    private JTextField txtTen = new JTextField(12);
    private JButton btnTao = new JButton("Tạo");
    private JLabel lblKetQua = new JLabel("Chưa có Pokemon");

    public ViDuSwing() {
        super("Ví dụ Swing");
        setSize(420, 110);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Tên:"));
        add(txtTen);
        add(btnTao);
        add(lblKetQua);

        btnTao.addActionListener(e -> {
            Pokemon p = new PokemonNuoc(txtTen.getText());
            lblKetQua.setText(p.toString());
        });
    }

    public static void main(String[] args) {
        new ViDuSwing().setVisible(true);
    }
}