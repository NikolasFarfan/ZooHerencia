public class Perro extends Animal {
    private Collar collar;

    public Perro(String nombre, Collar collar) {
        super(nombre);
        this.collar = collar;
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " ladra: ¡Guau guau!");
    }

    public void mostrarCollar() {
        System.out.println("El perro " + nombre + " tiene un collar de color " + collar.getColor());
    }
}


