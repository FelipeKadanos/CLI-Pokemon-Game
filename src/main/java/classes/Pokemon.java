package classes;

public class Pokemon extends Animal{
    private String nome = "-Pokemon desconhecido-";
    private Afinidade afinidade;
    private String alimentacao = "Picanha";

    public Pokemon() { }

    public Pokemon(String cor) {
        this.cor = cor;
    }

    public Pokemon(String nome, String tipo) {
        this.nome = nome; this.tipo = tipo;
    }

    public Pokemon(String nome, String tipo, String raridade) {
        this.nome = nome; this.tipo = tipo; this.raridade = raridade;
    }

    @Override
    public void atacarCoisas(String coisaAtacavel) {
        System.out.println(this.nome);
        if (this.tipo != "") System.out.println("Tipo: " + this.tipo);
        super.atacarCoisas(coisaAtacavel);
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setTipo(String novoTipo) {
        this.tipo = novoTipo;
    }

    public void setRaridade(String novoRaridade) {
        this.raridade = novoRaridade;
    }

    public void setCor(String novoCor) {
        this.cor = novoCor;
    }

    public void setAfinidade(Afinidade novaAfinidade) {
        this.afinidade = novaAfinidade;
    }

    public void alimentar(String alimento) {
        if (alimento != alimentacao) {
            this.atacarCoisas("VOCÊ!!");
            System.out.println(nome + " so come: " + alimentacao);
        } else {
            System.out.println(nome + " esta comendo: " + alimento);
        }
    }

    @Override
    public void emitirSom(String som) {
        System.out.println(this.nome);
        if (this.tipo != "") System.out.println("Tipo: " + this.tipo);
        super.emitirSom(som);
    }
}
