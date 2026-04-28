package classes;

public class Animal {
    protected String tipo = "";
    protected String raridade = "";
    protected String cor = "";

    public void atacarCoisas(String coisaAtacavel) {
        System.out.println("Vou atacar: " + coisaAtacavel);
        System.out.println(" ");
    }

    public void emitirSom(String som) {
        System.out.println("Diz: " + som);
        System.out.println(" ");
    }
}