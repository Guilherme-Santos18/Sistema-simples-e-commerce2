package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Pedido;
import entities.enums.MeioPagamento;

public class Programa {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Pedido pedido1 = new Pedido("Iphone 15 PRO MAX", 18031904, MeioPagamento.CARTAO_DE_CREDITO_3X, 15000.99);
		double montanteFinalValorCompra = pedido1.getMeioPagamento().calcularValorFinal(pedido1.getValorDaCompra());
		System.out.println(pedido1);
		System.out.println("Dados da compra: ");
		System.out.println("Meio de pagamento: " + pedido1.getMeioPagamento());
		System.out.println("Valor final da compra: " + String.format("%.2f", montanteFinalValorCompra));
		
		System.out.print("Deseja fazer um novo pedido? (y/n): ");
		char aux = sc.next().charAt(0);
		
		if(aux == 'y' || aux == 'Y') {
			Pedido pedidoGuilherme = encomendaPedido(sc);
			System.out.println("Pedido concluido com sucesso!");
			System.out.println("Valor total da compra: " + pedidoGuilherme.getMeioPagamento().calcularValorFinal(pedidoGuilherme.getValorDaCompra()));
		}
		else {
			System.exit(0);
		}
		
	}
	
	private static void exibirMenuMeiosPagamento() {
		System.out.println(" ----- MEIOS DE PAGAMENTOS VALIDOS -----");
		System.out.println("PIX");
		System.out.println("BOLETO");
		System.out.println("CARTAO DE CREDITO 1X ");
		System.out.println("CARTAO DE CREDITO 2X ");
		System.out.println("CARTAO DE CREDITO 3X ");
		System.out.println("--------------------------------------------------------------");


	}
	
	private static Pedido encomendaPedido(Scanner sc ) {
		System.out.println("Digite os dados para concluir o pedido: ");
		sc.nextLine();
		System.out.print("Nome do produto: ");
		String nome = sc.nextLine();
		System.out.print("Id do produto: ");
		Integer id = sc.nextInt();
		exibirMenuMeiosPagamento();
		System.out.print("Escolha o meio de pagamento: ");
		sc.nextLine();
		String meioParaPagamento = sc.nextLine();
		System.out.print("Valor do produto: ");
		Double valor = sc.nextDouble();
		
		return new Pedido(nome, id, MeioPagamento.valueOf(meioParaPagamento), valor);
		
		
	}
	

}
