package Smart;

public class SistemaSmartPhone {

	public static void main(String[] args) {
		SmartPhone smartphone1 = new SmartPhone ();
		smartphone1.marca = "Iphone";
		smartphone1.armazenamento = 512;
		smartphone1.tamanhoTela = 12.0;
		
		System.out.println("Marca: " + smartphone1.marca + " | Armazenamento: " + smartphone1.armazenamento + " | Tamanho da tela: " + smartphone1.tamanhoTela );

	}

}
