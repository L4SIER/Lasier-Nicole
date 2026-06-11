package model;

import enums.Elementos;
import enums.Raridade;
/**CLASSE ABSTRATA
 * Representa um personagem qualquer
 * com atributos comuns a todos os tipos de personagens.
 * Esta classe é abstrata.
 */
public abstract class Personagem {
    private String nome;
    private int nivel;
    private int vida;

    private Elementos elemento;
    private Raridade raridade;

    //Construtor dos atributos do personagem
    public Personagem(String nome, int nivel,int vida, 
        Elementos elemento, Raridade raridade) {
        this.nome = nome;
        this.nivel = nivel;
        this.vida = vida;
        this.elemento = elemento;
        this.raridade = raridade;
    }
        /** Método abstrato para o ataque do personagem, 
        * que deve ser implementado por cada tipo específico de personagem. */
    public abstract void atacar();

     /** Método para exibir as informações do personagem */ 
    public void exibirFicha() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida Atual: " + this.vida + " HP");
        System.out.println("Nível: " + this.nivel);
        System.out.println("Elemento Nativo: " + this.elemento);
        System.out.println("Raridade: " + this.raridade + " (Mult. Dano: x" + this.raridade.getMultiplicadorDano() + ")");
    }
        /** Método para receber dano, reduzindo a vida do personagem. */
    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
            System.out.println(this.nome + " foi derrotado!");
        } else {
            System.out.println(this.nome + " recebeu " + dano + " de dano. Vida restante: " + this.vida + " HP");
        }
    }
        /** Método para subir de nível, aumentando o nível e a vida do personagem. */
    public void subirNivel() {
        this.nivel++;
        this.vida += 15; // ganha vida ao subir de nível
        System.out.println(this.nome + " subiu para o nível " + this.nivel + "! (+15 HP)");
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = vida; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public Elementos getElemento() { return elemento; }
    public void setElemento(Elementos elemento) { this.elemento = elemento; }

    public Raridade getRaridade() { return raridade; }
    public void setRaridade(Raridade raridade) { this.raridade = raridade; }
}
