package classes;

public class Pokemon {
    private String nome = "-Pokemon desconhecido-";
    private String tipo = "";
    private String raridade = "";
    private String cor = "";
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

    public void atacarCoisas(String coisaAtacavel) {
        System.out.println(this.nome);
        if (this.tipo != "") System.out.println("Tipo: " + this.tipo);
        System.out.println("Vou atacar: " + coisaAtacavel);
        System.out.println(" ");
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
}
