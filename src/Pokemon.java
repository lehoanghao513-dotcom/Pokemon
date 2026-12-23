public class Pokemon {
    public static final int CAP_TOI_DA = 100;
    public static final String HE_THUONG = "Thường";
    public static final String HE_NUOC = "Nước";
    public static final String HE_LUA = "Lửa";
    public static final String HE_DIEN = "Điện";

    private String ten;
    private int capDo;
    private int mauToiDa;
    private int mau;
    private int sucTanCong;

    public Pokemon(String ten, int capDo, int mauToiDa, int sucTanCong) {
        this.ten = ten;
        this.capDo = capDo;
        this.mauToiDa = mauToiDa;
        this.mau = mauToiDa;
        this.sucTanCong = sucTanCong;
    }

    public Pokemon(String ten) {
        this(ten, 5, 100, 20);
    }

    public String getTen() { return ten; }
    public int getCapDo() { return capDo; }
    public int getMauToiDa() { return mauToiDa; }
    public int getMau() { return mau; }
    public int getSucTanCong() { return sucTanCong; }

    // Nhóm A - lớp con sẽ ghi đè
    public String getHe() { return HE_THUONG; }
    public String getTenChieu() { return "Va chạm"; }
    public String layChiSoRieng() { return ""; }
    public int tinhSatThuong() { return sucTanCong + capDo; }
    public double tinhHeSo(Pokemon doiThu) { return 1.0; }

    @Override
    public String toString() {
        return ten + " [" + getHe() + "] Lv." + capDo + " HP " + mau + "/" + mauToiDa;
    }

    // Nhóm B - phương thức nạp chồng
    public boolean tangCap(int soCap) {
        if (soCap <= 0 || capDo + soCap > CAP_TOI_DA) {
            return false;
        }
        capDo += soCap;
        mauToiDa += 5 * soCap;
        mau += 5 * soCap;
        return true;
    }

    public boolean tangCap() {
        return tangCap(1);
    }

    public void hoiMau() {
        mau = mauToiDa;
    }

    public boolean hoiMau(int luong) {
        if (luong <= 0) {
            return false;
        }
        mau = Math.min(mauToiDa, mau + luong);
        return true;
    }

    public int tanCong(Pokemon doiThu) {
        if (doiThu == null || doiThu == this || daKietSuc()) {
            return 0;
        }
        int satThuong = (int) Math.round(tinhSatThuong() * tinhHeSo(doiThu));
        return doiThu.nhanSatThuong(satThuong);
    }

    public int tanCong(Pokemon doiThu, int soLan) {
        int tong = 0;
        for (int i = 0; i < soLan; i++) {
            tong = tong + tanCong(doiThu);
        }
        return tong;
    }

    // Nhóm C - phần chung còn lại
    public int nhanSatThuong(int satThuong) {
        if (satThuong <= 0) {
            return 0;
        }
        int mauMat = Math.min(satThuong, mau);
        mau -= mauMat;
        return mauMat;
    }

    public boolean daKietSuc() {
        return mau == 0;
    }
}