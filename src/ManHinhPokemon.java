import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class ManHinhPokemon extends JFrame {
    private static final String[] TEN_COT =
            {"Tên", "Hệ", "Cấp", "Máu", "Sát thương", "Chiêu"};

    private DanhSachPokemon danhSach;

    // Vùng tạo Pokemon
    private JComboBox<String> cboHe = new JComboBox<>(
            new String[]{Pokemon.HE_NUOC, Pokemon.HE_LUA, Pokemon.HE_DIEN});
    private JTextField txtTen = new JTextField();
    private JTextField txtCapDo = new JTextField();
    private JTextField txtMau = new JTextField();
    private JTextField txtTanCong = new JTextField();
    private JLabel lblRieng = new JLabel();
    private JTextField txtRieng = new JTextField();
    private JButton btnTao = new JButton("Tạo Pokemon");
    private JButton btnTaoNhanh = new JButton("Tạo nhanh (chỉ cần tên)");

    // Vùng danh sách và hình vẽ
    private DefaultTableModel moHinhBang = new DefaultTableModel(TEN_COT, 0);
    private JTable bangPokemon = new JTable(moHinhBang);
    private KhungPokemon khungVe = new KhungPokemon();

    // Vùng thao tác và thi đấu
    private JButton btnTangCap = new JButton("Tăng cấp");
    private JButton btnHoiMau = new JButton("Hồi máu");
    private JButton btnXoa = new JButton("Xóa");
    private JComboBox<Pokemon> cboDoiThu = new JComboBox<>();
    private JSpinner spnSoLan = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
    private JButton btnTanCong = new JButton("Tấn công");
    private JLabel lblTrangThai = new JLabel("Chọn một Pokemon trong bảng.");
    private JLabel lblTongHop = new JLabel();

    public ManHinhPokemon(DanhSachPokemon danhSach) {
        super("Trại huấn luyện Pokemon");
        this.danhSach = danhSach;

        setSize(960, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(taoKhungNhapLieu(), BorderLayout.NORTH);
        add(taoKhungBang(), BorderLayout.CENTER);
        add(khungVe, BorderLayout.EAST);
        add(taoKhungThaoTac(), BorderLayout.SOUTH);

        ganSuKien();
        capNhatTheoHe();
        napBang();
    }

    private JPanel taoKhungNhapLieu() {
        JPanel oNhap = new JPanel(new GridLayout(3, 4, 10, 6));
        oNhap.add(new JLabel("Hệ:"));
        oNhap.add(cboHe);
        oNhap.add(new JLabel("Tên:"));
        oNhap.add(txtTen);
        oNhap.add(new JLabel("Cấp độ (1-100):"));
        oNhap.add(txtCapDo);
        oNhap.add(new JLabel("Máu tối đa (10-999):"));
        oNhap.add(txtMau);
        oNhap.add(new JLabel("Sức tấn công (1-200):"));
        oNhap.add(txtTanCong);
        oNhap.add(lblRieng);
        oNhap.add(txtRieng);

        JPanel hangNut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        hangNut.add(btnTao);
        hangNut.add(btnTaoNhanh);

        JPanel khung = new JPanel(new BorderLayout());
        khung.setBorder(BorderFactory.createTitledBorder("Tạo Pokemon mới"));
        khung.add(oNhap, BorderLayout.CENTER);
        khung.add(hangNut, BorderLayout.SOUTH);
        return khung;
    }

    private JScrollPane taoKhungBang() {
        bangPokemon.setDefaultEditor(Object.class, null);
        bangPokemon.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bangPokemon.setRowHeight(24);
        JScrollPane cuon = new JScrollPane(bangPokemon);
        cuon.setBorder(BorderFactory.createTitledBorder("Danh sách Pokemon"));
        return cuon;
    }

    private JPanel taoKhungThaoTac() {
        JPanel hangNut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hangNut.add(btnTangCap);
        hangNut.add(btnHoiMau);
        hangNut.add(btnXoa);
        hangNut.add(new JLabel("   Đối thủ:"));
        hangNut.add(cboDoiThu);
        hangNut.add(new JLabel("Số lần:"));
        hangNut.add(spnSoLan);
        hangNut.add(btnTanCong);

        JPanel khung = new JPanel(new GridLayout(3, 1));
        khung.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        khung.add(hangNut);
        khung.add(lblTrangThai);
        khung.add(lblTongHop);
        return khung;
    }

    private void napBang() {
        Object doiThuCu = cboDoiThu.getSelectedItem();
        moHinhBang.setRowCount(0);
        cboDoiThu.removeAllItems();
        for (int i = 0; i < danhSach.getSoLuong(); i++) {
            Pokemon p = danhSach.get(i);
            moHinhBang.addRow(new Object[]{
                    p.getTen(),
                    p.getHe(),
                    p.getCapDo(),
                    p.getMau() + "/" + p.getMauToiDa(),
                    p.tinhSatThuong(),
                    p.getTenChieu()
            });
            cboDoiThu.addItem(p);
        }
        if (doiThuCu != null) {
            cboDoiThu.setSelectedItem(doiThuCu);
        }
        lblTongHop.setText("Tổng số: " + danhSach.getSoLuong()
                + "  |  Nước: " + danhSach.getSoLuong(Pokemon.HE_NUOC)
                + "  |  Lửa: " + danhSach.getSoLuong(Pokemon.HE_LUA)
                + "  |  Điện: " + danhSach.getSoLuong(Pokemon.HE_DIEN));
    }

    private void napBang(int dongChon) {
        napBang();
        bangPokemon.setRowSelectionInterval(dongChon, dongChon);
    }

    private void ganSuKien() {
        cboHe.addActionListener(e -> capNhatTheoHe());
        btnTao.addActionListener(e -> taoPokemon());
        btnTaoNhanh.addActionListener(e -> taoNhanh());
        btnTangCap.addActionListener(e -> tangCap());
        btnHoiMau.addActionListener(e -> hoiMau());
        btnXoa.addActionListener(e -> xoaPokemon());
        btnTanCong.addActionListener(e -> tanCong());
        bangPokemon.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiChiTiet();
            }
        });
    }

    private void capNhatTheoHe() {
        int he = cboHe.getSelectedIndex();
        if (he == 0) {
            lblRieng.setText("Áp lực nước (0-100):");
        } else if (he == 1) {
            lblRieng.setText("Nhiệt độ (0-2000):");
        } else {
            lblRieng.setText("Điện áp (0-1000):");
        }
    }

    private void taoPokemon() {
        String ten = txtTen.getText().trim();
        if (ten.isEmpty()) {
            baoLoi("Tên không được để trống.", txtTen);
            return;
        }
        int capDo = docSoNguyen(txtCapDo, "Cấp độ", 1, Pokemon.CAP_TOI_DA);
        if (capDo < 0) return;
        int mau = docSoNguyen(txtMau, "Máu tối đa", 10, 999);
        if (mau < 0) return;
        int tanCong = docSoNguyen(txtTanCong, "Sức tấn công", 1, 200);
        if (tanCong < 0) return;

        int he = cboHe.getSelectedIndex();
        Pokemon p;
        if (he == 0) {
            int apLuc = docSoNguyen(txtRieng, "Áp lực nước", 0, 100);
            if (apLuc < 0) return;
            p = new PokemonNuoc(ten, capDo, mau, tanCong, apLuc);
        } else if (he == 1) {
            int nhietDo = docSoNguyen(txtRieng, "Nhiệt độ", 0, 2000);
            if (nhietDo < 0) return;
            p = new PokemonLua(ten, capDo, mau, tanCong, nhietDo);
        } else {
            int dienAp = docSoNguyen(txtRieng, "Điện áp", 0, 1000);
            if (dienAp < 0) return;
            p = new PokemonDien(ten, capDo, mau, tanCong, dienAp);
        }
        themVaoDanhSach(p);
    }

    private void taoNhanh() {
        String ten = txtTen.getText().trim();
        if (ten.isEmpty()) {
            baoLoi("Tên không được để trống.", txtTen);
            return;
        }
        int he = cboHe.getSelectedIndex();
        if (he == 0) {
            themVaoDanhSach(new PokemonNuoc(ten));
        } else if (he == 1) {
            themVaoDanhSach(new PokemonLua(ten));
        } else {
            themVaoDanhSach(new PokemonDien(ten));
        }
    }

    private void themVaoDanhSach(Pokemon p) {
        if (!danhSach.them(p)) {
            baoLoi("Pokemon tên " + p.getTen() + " đã tồn tại.", txtTen);
            return;
        }
        napBang(danhSach.getSoLuong() - 1);
        lblTrangThai.setText("Đã tạo " + p);
        xoaTrangForm();
    }

    private int docSoNguyen(JTextField o, String tenO, int nhoNhat, int lonNhat) {
        try {
            int so = Integer.parseInt(o.getText().trim());
            if (so >= nhoNhat && so <= lonNhat) {
                return so;
            }
        } catch (NumberFormatException ex) {
            // Báo lỗi chung bên dưới
        }
        baoLoi(tenO + " phải là số nguyên từ " + nhoNhat
                + " đến " + lonNhat + ".", o);
        return -1;
    }

    private void xoaTrangForm() {
        txtTen.setText("");
        txtCapDo.setText("");
        txtMau.setText("");
        txtTanCong.setText("");
        txtRieng.setText("");
        txtTen.requestFocus();
    }

    private void baoLoi(String thongBao) {
        JOptionPane.showMessageDialog(this, thongBao, "Lỗi",
                JOptionPane.ERROR_MESSAGE);
    }

    private void baoLoi(String thongBao, JTextField oSai) {
        baoLoi(thongBao);
        oSai.requestFocus();
        oSai.selectAll();
    }

    private Pokemon layPokemonDangChon() {
        int dong = bangPokemon.getSelectedRow();
        if (dong < 0) return null;
        return danhSach.get(dong);
    }

    private void hienThiChiTiet() {
        Pokemon p = layPokemonDangChon();
        khungVe.hienThi(p);
        if (p != null) {
            lblTrangThai.setText(p + " - Chiêu " + p.getTenChieu()
                    + ", " + p.layChiSoRieng());
        }
    }

    private void tangCap() {
        Pokemon p = layPokemonDangChon();
        if (p == null) {
            baoLoi("Hãy chọn một Pokemon trong bảng.");
            return;
        }
        if (!p.tangCap()) {
            baoLoi(p.getTen() + " đã đạt cấp tối đa.");
            return;
        }
        napBang(bangPokemon.getSelectedRow());
        lblTrangThai.setText(p.getTen() + " lên cấp " + p.getCapDo() + ".");
    }

    private void hoiMau() {
        Pokemon p = layPokemonDangChon();
        if (p == null) {
            baoLoi("Hãy chọn một Pokemon trong bảng.");
            return;
        }
        p.hoiMau();
        napBang(bangPokemon.getSelectedRow());
        lblTrangThai.setText(p.getTen() + " đã hồi đầy máu.");
    }

    private void xoaPokemon() {
        Pokemon p = layPokemonDangChon();
        if (p == null) {
            baoLoi("Hãy chọn một Pokemon trong bảng.");
            return;
        }
        String cauHoi = "Xóa Pokemon " + p.getTen() + "?";
        int ketQua = JOptionPane.showConfirmDialog(this, cauHoi,
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (ketQua == JOptionPane.YES_OPTION) {
            danhSach.xoaTheoTen(p.getTen());
            napBang();
            khungVe.hienThi(null);
            lblTrangThai.setText("Đã xóa " + p.getTen() + ".");
        }
    }

    private void tanCong() {
        Pokemon p = layPokemonDangChon();
        Pokemon doiThu = (Pokemon) cboDoiThu.getSelectedItem();
        if (p == null) {
            baoLoi("Hãy chọn một Pokemon trong bảng.");
            return;
        }
        if (p == doiThu) {
            baoLoi("Pokemon không thể tự tấn công chính mình.");
            return;
        }
        if (p.daKietSuc() || doiThu.daKietSuc()) {
            baoLoi("Pokemon đã kiệt sức không thể thi đấu. Hãy hồi máu trước.");
            return;
        }
        int soLan = (Integer) spnSoLan.getValue();
        int mauMat = (soLan == 1) ? p.tanCong(doiThu) : p.tanCong(doiThu, soLan);
        String ketQua = p.getTen() + " dùng " + p.getTenChieu() + " (hệ số "
                + p.tinhHeSo(doiThu) + "): " + doiThu.getTen()
                + " mất " + mauMat + " máu";
        if (doiThu.daKietSuc()) {
            ketQua = ketQua + " và kiệt sức!";
        }
        napBang(bangPokemon.getSelectedRow());
        lblTrangThai.setText(ketQua);
    }
}