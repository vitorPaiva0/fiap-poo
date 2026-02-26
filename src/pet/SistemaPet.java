package pet;

public class SistemaPet {

	public static void main(String[] args) {
		Pet pet1 = new Pet ();
		pet1.nome = "Huck";
		pet1.idade = 4;
		pet1.especie = "Caramelo";
		
		System.out.println("--- Sistema Pet ---");
        System.out.println("Nome: " + pet1.nome + " | Idade: " + pet1.idade + " | Especie: " + pet1.especie );

	}

}
