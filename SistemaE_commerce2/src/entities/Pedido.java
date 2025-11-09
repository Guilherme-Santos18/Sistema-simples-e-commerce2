package entities;

import entities.enums.MeioPagamento;

public class Pedido {
	
	private String nomeProduto;
	private Integer idProduto;
	private MeioPagamento meioPagamento;
	private Double valorDaCompra;
	
	public Pedido(String nomeProduto, Integer idProduto, MeioPagamento meioPagamento, Double valorDaCompra) {
		this.nomeProduto = nomeProduto;
		this.idProduto = idProduto;
		this.meioPagamento = meioPagamento;
		this.valorDaCompra = valorDaCompra;
	}

	
	public String getNomeProduto() {
		return nomeProduto;
	}


	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}


	public Integer getIdProduto() {
		return idProduto;
	}


	public void setIdProduto(Integer idProduto) {
		this.idProduto = idProduto;
	}


	public MeioPagamento getMeioPagamento() {
		return meioPagamento;
	}


	public Double getValorDaCompra() {
		return valorDaCompra;
	}


	public void setValorDaCompra(Double valorDaCompra) {
		this.valorDaCompra = valorDaCompra;
	}


	@Override
	public String toString() {
		return "Pedido [nomeProduto=" + nomeProduto + ", idProduto=" + idProduto + ", meioPagamento=" + meioPagamento
				+ ", valorDaCompra=" + valorDaCompra + "]";
	}
	
	

}
