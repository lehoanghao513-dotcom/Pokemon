public class PokemonLua extends Pokemon {
    private int nhietDo;

    public PokemonLua(String ten, int capDo, int mauToiDa, int sucTanCong,
                      int nhietDo) {
        super(ten, capDo, mauToiDa, sucTanCong);
        this.nhietDo = nhietDo;
    }

    public PokemonLua(String ten) {
        super(ten);
        this.nhietDo = 500;
    }

    public int getNhietDo() {
        return nhietDo;
    }

    @Override
    public String getHe() {
        return HE_LUA;
    }

    @Override
    public String getTenChieu() {
        return "Phun lửa";
    }

    @Override
    public String layChiSoRieng() {
        return "Nhiệt độ: " + nhietDo;
    }

    @Override
    public int tinhSatThuong() {
        int satThuong = super.tinhSatThuong() + nhietDo / 50;
        if (getMau() * 2 < getMauToiDa()) {
            satThuong = satThuong * 3 / 2;
        }
        return satThuong;
    }

    @Override
    public double tinhHeSo(Pokemon doiThu) {
        if (doiThu.getHe().equals(HE_NUOC) || doiThu.getHe().equals(HE_LUA)) {
            return 0.5;
        }
        return super.tinhHeSo(doiThu);
    }
}