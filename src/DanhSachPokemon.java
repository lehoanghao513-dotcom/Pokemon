import java.util.ArrayList;

public class DanhSachPokemon {
    private ArrayList<Pokemon> danhSach = new ArrayList<>();

    public boolean them(Pokemon p) {
        if (p == null || timTheoTen(p.getTen()) != null) {
            return false;
        }
        danhSach.add(p);
        return true;
    }

    public Pokemon timTheoTen(String ten) {
        for (Pokemon p : danhSach) {
            if (p.getTen().equalsIgnoreCase(ten)) {
                return p;
            }
        }
        return null;
    }

    public boolean xoaTheoTen(String ten) {
        Pokemon p = timTheoTen(ten);
        if (p == null) {
            return false;
        }
        danhSach.remove(p);
        return true;
    }

    public Pokemon get(int viTri) {
        return danhSach.get(viTri);
    }

    public int getSoLuong() {
        return danhSach.size();
    }

    public int getSoLuong(String he) {
        int dem = 0;
        for (Pokemon p : danhSach) {
            if (p.getHe().equals(he)) {
                dem++;
            }
        }
        return dem;
    }
}