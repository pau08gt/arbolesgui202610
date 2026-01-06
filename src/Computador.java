public class Computador {
    private int id;
    private String marca;
    private float precio;
    private int gbRam;
    private int gbNvme;

    public Computador(int id, String marca, float precio, int gbRam, int gbNvme) {
        this.id = id;
        this.marca = marca;
        this.precio = precio;
        this.gbRam = gbRam;
        this.gbNvme = gbNvme;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getGbRam() {
        return gbRam;
    }

    public void setGbRam(int gbRam) {
        this.gbRam = gbRam;
    }

    public int getGbNvme() {
        return gbNvme;
    }

    public void setGbNvme(int gbNvme) {
        this.gbNvme = gbNvme;
    }

    @Override
    public String toString() {
        return "Computador" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", precio=" + precio +
                ", gbRam=" + gbRam +
                ", gbNvme=" + gbNvme +"\n";
    }
}
