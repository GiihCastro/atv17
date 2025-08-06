package fauna;

public class Cachorro extends Mamifero implements AnimalDomesticado, AnimalEstimacao {

    private String tamanho;
    private String raca;

    public Cachorro(String nome, String tamanho, String raca) {
        super(nome);
        this.tamanho = tamanho;
        this.raca = raca;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getRaca() {
        return raca;
    }

    @Override
    public String amamentar() {
        return "Cachorro mamando quando filhote.";
    }

    @Override
    public String emitirSom() {
        return "Au au!";
    }

    @Override
    public void alimentar() {
        System.out.println("Cachorro comendo ração.");
    }


    @Override
    public void levarVeterinario() {
        System.out.println("Levando o cachorro para a vacina anual.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Ligando para a clínica veterinária.");
    }

    @Override
    public void brincar() {
        System.out.println("Cachorro brincando de buscar a bolinha.");
    }

    @Override
    public void levarPassear() {
        System.out.println("Cachorro passeando na coleira.");
    }
}
