package livro;

public class SistemaLivroPrincipal {

	public static void main(String[] args) {
		
		Livro livro1 = new Livro();
		livro1.titulo = "Olá Mundo";
		livro1.autor = "Machado de Asis";
		livro1.numeroPaginas = 2000;
		
		System.out.println("--- Sistema Livro ---");
        System.out.println("Titulo: " + livro1.titulo + " | autor: " + livro1.autor + " | Numero de Paginas: " + livro1.numeroPaginas );
		
	}

}
