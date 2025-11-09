package entities.enums;

public enum MeioPagamento {
	
	PIX {
		@Override
		public double calcularValorFinal(double valorOriginal) {
			return valorOriginal * 0.95;
		}
	},
	
	BOLETO {
		@Override
		public double calcularValorFinal(double valorOriginal) {
			return valorOriginal ;
		}
	},
	CARTAO_DE_CREDITO_1X {
		@Override
		public double calcularValorFinal(double valorOriginal) {
			return valorOriginal * 1.02;
		}
	},
	CARTAO_DE_CREDITO_2X {
		@Override
		public double calcularValorFinal(double valorOriginal) {
			return valorOriginal * 1.04;
		}
	},
	CARTAO_DE_CREDITO_3X {
		@Override
		public double calcularValorFinal(double valorOriginal) {
			return valorOriginal * 1.06;
		}
	};
	
	
	public abstract double calcularValorFinal (double valorOriginal);



}
