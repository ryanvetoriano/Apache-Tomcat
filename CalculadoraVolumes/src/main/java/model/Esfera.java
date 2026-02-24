package model;

public class Esfera implements FiguraInterface {

	private Double raio;

	public Esfera() {

	};

	public Esfera(Double raio) {
		setRaio(raio);
	};

	public Double getRaio() {
		return raio;
	}

	public void setRaio(Double raio) {
		this.raio = raio;
	}

	@Override
	public Double calcularVolume() {
		return (4 / 3) * Math.PI * Math.pow(raio, 3);
	}

}
