public class PokemonDien extends Pokemon {
    private int dienAp;

    public PokemonDien(String ten, int capDo, int mauToiDa, int sucTanCong,
                       int dienAp) {
        super(ten, capDo, mauToiDa, sucTanCong);
        this.dienAp = dienAp;
    }

    public PokemonDien(String ten) {
        super(ten);
        this.dienAp = 220;
    }

    public int getDienAp() {
        return dienAp;
    }

    @Override
    public String getHe() {
        return HE_DIEN;
    }

    @Override
    public String getTenChieu() {
        return "Sốc điện";
    }

    @Override
    public String layChiSoRieng() {
        return "Điện áp: " + dienAp;
    }

    @Override
    public int tinhSatThuong() {
        return super.tinhSatThuong() + dienAp / 25;
    }

    @Override
    public double tinhHeSo(Pokemon doiThu) {
        if (doiThu.getHe().equals(HE_NUOC)) {
            return 2.0;
        }
        if (doiThu.getHe().equals(HE_DIEN)) {
            return 0.5;
        }
        return super.tinhHeSo(doiThu);
    }
}