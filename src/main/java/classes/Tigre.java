package classes;

public class Tigre extends Animal{
    @Override
    public void atacarCoisas(String coisaAtacavel) {
        System.out.println("Tigre: ");
        super.atacarCoisas(coisaAtacavel);
    }

    @Override
    public void emitirSom(String som) {
        System.out.println("Tigre: ");
        super.emitirSom(som);
    }
}