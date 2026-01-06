public class Nodo {
    private Computador cpu;
    private Nodo izquierdo;
    private Nodo derecho;

    public Nodo(Computador cpu, Nodo izquierdo, Nodo derecho) {
        this.cpu = cpu;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }

    public Computador getCpu() {
        return cpu;
    }

    public void setCpu(Computador cpu) {
        this.cpu = cpu;
    }

    public Nodo getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }

    public Nodo getDerecho() {
        return derecho;
    }

    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }
}
