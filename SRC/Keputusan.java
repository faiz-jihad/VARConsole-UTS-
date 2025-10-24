import java.util.UUID;

public class Keputusan {
    private String id;
    private String idKejadian;
    private String jenisKeputusan;
    private String catatan;

    public Keputusan(String idKejadian, String jenisKeputusan, String catatan) {
        this.id = UUID.randomUUID().toString();
        this.idKejadian = idKejadian;
        this.jenisKeputusan = jenisKeputusan;
        this.catatan = catatan;
    }

    public String getIdKejadian() {
        return idKejadian;
    }

    public String getJenisKeputusan() {
        return jenisKeputusan;
    }

    public String getCatatan() {
        return catatan;
    }

    public void tampilKeputusan() {
        System.out.printf("Hasil VAR: %s (%s)\n", jenisKeputusan, catatan);
    }
}
