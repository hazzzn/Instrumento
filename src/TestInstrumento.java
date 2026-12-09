import java.util.ArrayList;

public class TestInstrumento {


    public static void probarInstrumento(Instrumento i) {
        i.tocar();
    }

    public static void main(String[] args) {
        Instrumento[] instrumentos = new Instrumento[3];
        instrumentos[0] = new Guitarra("Guitarra eléctrica");
        instrumentos[1] = new Bateria("Batería acústica");
        instrumentos[2] = new Instrumento("Instrumento genérico");

        for (Instrumento instrumento : instrumentos) {
            instrumento.tocar();

            if (instrumento instanceof Bateria) {
                Bateria bateria = (Bateria) instrumento;
                bateria.golpearPlatillo();
            }
        }

        System.out.println("--- Con ArrayList y método estático ---");
        ArrayList<Instrumento> lista = new ArrayList<>();
        lista.add(new Guitarra("Guitarra española"));
        lista.add(new Bateria("Batería electrónica"));
        lista.add(new Instrumento("Flauta"));

        for (Instrumento i : lista) {
            probarInstrumento(i);
        }

        System.out.println("--- Casting incorrecto ---");
        Instrumento miInstrumento = new Guitarra("Guitarra rock");
        try {
            // Intentamos convertir una Guitarra a Bateria: compila pero falla en ejecución
            Bateria b = (Bateria) miInstrumento;
            b.golpearPlatillo();
        } catch (ClassCastException e) {
            System.out.println("Error: No se puede convertir una Guitarra a Bateria. " + e.getMessage());
        }
    }
}