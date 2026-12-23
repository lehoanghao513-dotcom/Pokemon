import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class UngDungPokemon {
    public static void main(String[] args) {
        DanhSachPokemon danhSach = taoDuLieuMau();

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception e) {
                // Dùng giao diện mặc định nếu không đặt được Nimbus
            }
            ManHinhPokemon manHinh = new ManHinhPokemon(danhSach);
            manHinh.setVisible(true);
        });
    }

    public static DanhSachPokemon taoDuLieuMau() {
        DanhSachPokemon ds = new DanhSachPokemon();
        ds.them(new PokemonNuoc("Squirtle", 10, 200, 20, 60));
        ds.them(new PokemonLua("Charmander", 10, 180, 26, 800));
        ds.them(new PokemonDien("Pikachu", 12, 160, 24, 500));
        ds.them(new PokemonNuoc("Psyduck"));
        return ds;
    }
}