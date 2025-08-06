package fauna;

public class MundoAnimal {
    public static void main(String[] args) {
        Cavalo spirit = new Cavalo("Spirit");
        Cachorro laika = new Cachorro("Laika", "Pequeno", "SRD (Sem Raça Definida)");
        

        System.out.println("## " + spirit.getNome() + " ##");
        System.out.println("Som: " + spirit.emitirSom());
        System.out.println("Herança (Mamífero): " + spirit.amamentar());
        spirit.alimentar();
        spirit.chamarVeterinario();
        System.out.println("------------------------------------");

        System.out.println("## " + laika.getNome() + " (" + laika.getRaca() + ") ##");
        System.out.println("Som: " + laika.emitirSom());
        laika.alimentar();
        laika.levarVeterinario();
        laika.brincar();
        laika.levarPassear();
        System.out.println("------------------------------------");
    }
}