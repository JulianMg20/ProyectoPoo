package co.edu.sena.mi_proyecto;

public class ClaseSimple03 {
}

class MusicalInstrument {

    private String nombre;
    private String tipo;
    private String marca;


    public MusicalInstrument(String nombre, String tipo, String marca) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.marca = marca;
    }


    public void showInfo() {
        System.out.println("Instrumento: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Marca: " + marca);
        System.out.println("---------------------------");
    }
}
class Main {
    public static void main(String[] args) {
        // Crear objetos de tipo MusicalInstrument
        MusicalInstrument guitarra = new MusicalInstrument("Guitarra Acústica", "Cuerda", "Yamaha");
        MusicalInstrument piano = new MusicalInstrument("Piano Digital", "Teclado", "Casio");
        MusicalInstrument bateria = new MusicalInstrument("Batería Completa", "Percusión", "Pearl");


        guitarra.showInfo();
        piano.showInfo();
        bateria.showInfo();
    }
}