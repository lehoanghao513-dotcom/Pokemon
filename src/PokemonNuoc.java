public class PokemonNuoc extends Pokemon {
    private int apLucNuoc;

    public PokemonNuoc(String ten, int capDo, int mauToiDa, int sucTanCong,
                       int apLucNuoc) {
        super(ten, capDo, mauToiDa, sucTanCong);
        this.apLucNuoc = apLucNuoc;
    }

    public PokemonNuoc(String ten) {
        super(ten);
        this.apLucNuoc = 30;
    }

    public int getApLucNuoc() {
        return apLucNuoc;
    }

    @Override
    public String getHe() {
        return HE_NUOC;
    }

    @Override
    public String getTenChieu() {
        return "Súng nước";
    }

    @Override
    public String layChiSoRieng() {
        return "Áp lực nước: " + apLucNuoc;
    }

    @Override
    public int tinhSatThuong() {
        return super.tinhSatThuong() + apLucNuoc / 5;
    }

    @Override
    public double tinhHeSo(Pokemon doiThu) {
        if (doiThu.getHe().equals(HE_LUA)) {
            return 2.0;
        }
        if (doiThu.getHe().equals(HE_NUOC)) {
            return 0.5;
        }
        return super.tinhHeSo(doiThu);
    }
}