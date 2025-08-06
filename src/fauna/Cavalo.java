package fauna;

public class Cavalo extends Mamifero implements AnimalDomesticado {

    public Cavalo(String nome) {
        super(nome);
    }

    @Override
    public String amamentar() {
        return "Cavalo mamando quando filhote.";
    }

    @Override
    public String emitirSom() {
        return "Relinchando!";
    }

    @Override
    public void alimentar() {
        System.out.println("Cavalo comendo feno.");
    }

    @Override
    public void levarVeterinario() {
        System.out.println("Levando o cavalo ao veterinário.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Chamando o veterinário para examinar o cavalo no estábulo.");
    }
}
