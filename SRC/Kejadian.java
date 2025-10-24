import java.util.UUID;

public class Kejadian {
    private String id;
    private double menit;
    private String jenis;
    private String pemain;
    private String tim;

    public Kejadian(double menit, String jenis, String pemain, String tim) {
        this.id = UUID.randomUUID().toString();
        this.menit = menit;
        this.jenis = jenis;
        this.pemain = pemain;
        this.tim = tim;
    }

    public String getId() {
        return id;
    }

    public double getMenit() {
        return menit;
    }

    public String getJenis() {
        return jenis;
    }

    public String getPemain() {
        return pemain;
    }

    public String getTim() {
        return tim;
    }

    public void tampilKejadian() {
        System.out.printf("[Menit %.0f] %s oleh %s (%s)\n", menit, jenis, pemain, tim);
    }
}
