package model;

public class Cubo implements FiguraInterface {

	private Double aresta;

	public Cubo() {

	};

	public Cubo(Double aresta) {
		setAresta(aresta);
	};

	public Double getAresta() {
		return aresta;
	}

	public void setAresta(Double aresta) {
		this.aresta = aresta;
	}

	@Override
	public Double calcularVolume() {
		return Math.pow(aresta, 3);
	}

}
