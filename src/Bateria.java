public class Bateria extends Instrumento {
    public Bateria(String nombre) {
        super(nombre);
    }

    @Override
    public void tocar() {
        System.out.println("Tocando la batería " + nombre + " con baquetas");
    }

    public void golpearPlatillo() {
        System.out.println("¡Crash! Golpeando el platillo de " + nombre);
    }
}
