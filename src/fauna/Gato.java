package fauna;

public class Gato extends Mamifero implements AnimalDomesticado, AnimalEstimacao {

    private String raca;

    public Gato(String nome, String raca) {
        super(nome);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    @Override
    public String amamentar() {
        return "Gato mamando quando filhote.";
    }

    @Override
    public String emitirSom() {
        return "Miau! Miau!";
    }

    @Override
    public void alimentar() {
        System.out.println("Gato comendo sachê de salmão.");
    }

    @Override
    public void levarVeterinario() {
        System.out.println("Levando o gato ao veterinário na caixa de transporte.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Ligando para o veterinário pois o gato não parece bem.");
    }

    @Override
    public void brincar() {
        System.out.println("Gato brincando com um novelo de lã.");
    }

    @Override
    public void levarPassear() {
        System.out.println("Gato se recusa a passear. Ele prefere a janela.");
    }
}
