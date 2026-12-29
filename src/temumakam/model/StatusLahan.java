package temumakam.model;

public enum StatusLahan {
    TERSEDIA("Tersedia"),
    HAMPIR_PENUH("Hampir Penuh"),
    PENUH("Penuh");

    private static final double BATAS_HAMPIR_PENUH = 0.10;

    private final String label;

    StatusLahan(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static StatusLahan dari(int lahanTersedia, int totalLahan) {
        if (lahanTersedia <= 0) {
            return PENUH;
        }
        if (lahanTersedia <= totalLahan * BATAS_HAMPIR_PENUH) {
            return HAMPIR_PENUH;
        }
        return TERSEDIA;
    }
}