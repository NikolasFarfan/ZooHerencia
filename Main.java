public class Main {
    public static void main(String[] args) {
        // Crear objetos
        Collar collarRojo = new Collar("Rojo");
        Perro perro = new Perro("Rocky", collarRojo);
        Gato gato = new Gato("Michi");

        // Veterinaria
        Consultorio consultorio1 = new Consultorio(101);
        Veterinaria vet = new Veterinaria(consultorio1);

        // Atender animales
        vet.atender(perro);
        vet.atender(gato);

        // Composición
        perro.mostrarCollar();

        // Genéricos
        Caja<Animal> caja = new Caja<>();
        caja.guardar(gato);
        System.out.println("En la caja está: " + caja.obtener().nombre);

        // Casting
        Animal a = new Perro("Firulais", new Collar("Azul"));
        if (a instanceof Perro) {
            Perro p = (Perro) a;
            p.sonido();
            p.mostrarCollar();
        }
    }
}


