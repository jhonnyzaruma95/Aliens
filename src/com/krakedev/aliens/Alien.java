package com.krakedev.aliens;

public class Alien {

	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}

	public Alien(int tamanio, String color) {

		if (tamanio < 5) {
			this.tamanio = 5;
		} else if (tamanio > 30) {
			this.tamanio = 30;
		} else {
			this.tamanio = tamanio;
		}

		this.color = color;

		this.precioCuerpo = this.tamanio * 0.20;
		this.precioExtremidad = this.tamanio * 0.10;
		this.precioOjo = this.tamanio * 0.05;
	}

	public void imprimir() {
		String mensaje;

		mensaje = "Tamanio: " + tamanio + " , Color: " + color + " , Numero de ojos: " + numeroOjos
				+ " , Numero de brazos: " + numeroBrazos + " , Numero de pies: " + numeroPies
				+ " , Precio de extremidad: " + precioExtremidad + " , Precio de ojo: " + precioOjo
				+ " , Precio de cuerpo: " + precioCuerpo;

		System.out.println(mensaje);

	}
	
	public boolean agregarBrazos(int cantidad) {
		
		if(numeroBrazos + numeroPies + cantidad <= 10 && cantidad > 0) {
			numeroBrazos = numeroBrazos + cantidad;
			return true;
		}else {
			return false;
		}
	}
	
    public boolean agregarPiernas(int cantidad) {
		
		if(numeroBrazos + numeroPies + cantidad <= 10 && cantidad > 0) {
			numeroPies = numeroPies + cantidad;
			return true;
		}else {
			return false;
		}
	}

}
