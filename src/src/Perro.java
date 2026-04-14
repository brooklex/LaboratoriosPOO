public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);


    }

    public void hacerSonido() {
        System.out.println("WOF,WOF");
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Raza" + raza);


    }
}
