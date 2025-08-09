package Estoque;

import java.util.Locale;
import java.util.Scanner;
import Entities.EntitiesEstoque;

public class EstoqueDeProdutos {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		EntitiesEstoque entitiesestoque = new EntitiesEstoque();
		System.out.println("Insira os dados do produto: ");
		System.out.print("Nome: ");
		entitiesestoque.nome = sc.nextLine();
		System.out.print("Preço: ");
		entitiesestoque.preco = sc.nextDouble();
		System.out.print("Quantidade no estoque: ");
		entitiesestoque.quantidade = sc.nextInt();
		
		System.out.println();
		System.out.println("Dados do produto: " + entitiesestoque);
		
		System.out.println();
		System.out.print("Entre com o número de produtos para serem adicionados no estoque: ");
		int quantidade = sc.nextInt();
		entitiesestoque.adicionarProduto(quantidade);
		
		System.out.println();
		System.out.println("Dados atualizados: " + entitiesestoque);
		
		System.out.println();
		System.out.print("Entre com o número de produtos para serem removidos no estoque: ");
		quantidade = sc.nextInt();
		entitiesestoque.removerProduto(quantidade);
		
		System.out.println();
		System.out.println("Dados atualizados: " + entitiesestoque);
		
		
		
		
		sc.close();

	}

}
