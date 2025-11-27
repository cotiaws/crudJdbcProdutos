package main;

import controllers.ProdutoController;

public class Main {

	public static void main(String[] args) {
		
		try {			
			var produtoController = new ProdutoController();
			produtoController.gerenciarProdutos();
		}
		catch(Exception e) {
			System.out.println("\nFALHA: " + e.getMessage());
		}
	}
}
