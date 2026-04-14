//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Perro perro=new Perro ("Fruno",1,"Yorkshire");
        Gato gato =new Gato ("Luna",3,true);

        System.out.println("Informacion  Perro");
        perro.mostrarInfo();
        System.out.println("Sonido:");
        perro.hacerSonido();

        System.out.println("Informacion Gato");
        gato.mostrarInfo();
        System.out.println("Sonido:");
        gato.hacerSonido();



    }
}