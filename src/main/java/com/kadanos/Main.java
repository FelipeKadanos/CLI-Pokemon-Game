package com.kadanos;

import classes.Afinidade;
import classes.Pokemon;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Pokemon desconhecido = new Pokemon();
        Pokemon gengar = new Pokemon("Gengar", "Sombrio");
        Pokemon pikachu = new Pokemon("Pikachu", "Eletrico", "raro");

        pikachu.atacarCoisas("outro pokemon");
        gengar.atacarCoisas("Pikachu");

        Pokemon testeMetodosSet = new Pokemon("Vermelho");
        testeMetodosSet.setNome("Charmander");
        testeMetodosSet.setTipo("Fogo");
        testeMetodosSet.setRaridade("raro");
        testeMetodosSet.setCor("Vermelho Fogo");

        // Atividade 15/04/2026:
        System.out.println(" ");
        System.out.println("Entrega da atividade de 15/04/2026");
        /* As saidas divergem pois o objeto "desconhecido" foi instaciado sem passar nenhum parametro no construtor.
         * Como na classe pokemon adicionei um valor para a variavel $nome, então quando ela é usada na
         * classe o valor que aparece é "-Pokemon desconhecido-"
         *
         * Ja para as saidas do objeto "pikachu" aparecendo como o esperado:
         * Nome do pokemon;
         * Tipo do pokemon (se foi passado como paramentro, o que é o nosso caso);
         * Vou atacar: [OBJETO_A_SER_ATACADO] */
        desconhecido.atacarCoisas("Gengar");
        pikachu.atacarCoisas("Pokemon desconhecido");


        
        // Atividade 22/04/2026:
        System.out.println(" ");
        System.out.println("Entrega da atividade de 22/04/2026");
        /* Implementando novas funcionalidades: */
        Pokemon charizard = new Pokemon("Charizard","Raricimo");
        System.out.println(" ");
        charizard.setAfinidade(Afinidade.AGRESSIVO);
        charizard.alimentar("lasanha");
        System.out.println(" ");
        charizard.alimentar("Picanha");
    }
}