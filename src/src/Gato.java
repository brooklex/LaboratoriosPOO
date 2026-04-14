public class Gato extends Mascota {
    protected boolean esDelInterior;

    public Gato(String nombre, int edad, boolean esDelInterior) {
        super(nombre, edad);
        this.esDelInterior = esDelInterior;

    }

    public void hacerSonido() {
        System.out.println("miauu,miauu");
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println(" ¿es de interior? " + (esDelInterior ? "Si" : "No"));


    }
}
