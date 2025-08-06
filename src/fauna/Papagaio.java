package fauna;

public class Papagaio extends Ave {

    public Papagaio(String nome) {
        super(nome);
    }

    @Override
    public String voar() {
        return "Voando baixo dentro de casa.";
    }

    @Override
    public String emitirSom() {
        return "Cocó";
    }
}
