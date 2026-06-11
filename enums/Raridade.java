package enums;
/** ENUM
 * Enumeração completa que 
 * define o nível de raridade do personagem.
 */
public enum Raridade {
    COMUM(1,1.0),
    INCOMUN(5, 1.2),
    RARO(10, 1.5),
    ÉPICO(25, 1.8),
    LENDARIO(50, 2.5);

//atributos privados para cada raridade
    private final int nivelMinimo;
    private final double multiplicadorDano;

    //construtor para inicializar os atributos
    Raridade(int nivelMinimo, double multiplicadorDano) {
        this.nivelMinimo = nivelMinimo;
        this.multiplicadorDano = multiplicadorDano;
    }

    //métodos getters para acessar os atributos
    public int getNivelMinimo() {
        return nivelMinimo;
    }

    public double getMultiplicadorDano() {
        return multiplicadorDano;
    }
}


