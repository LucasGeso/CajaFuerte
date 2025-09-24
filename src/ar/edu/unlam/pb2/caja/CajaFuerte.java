package ar.edu.unlam.pb2.caja;

public class CajaFuerte {
	
	private Boolean estaAbierta = true;
	private Integer clave = null;
	private Boolean bloqueada = false;
	private Integer intentos = 0;
	private static Integer LIMITE_INTENTOS = 3;
	
	
	public CajaFuerte() {
		
	}
	
	public Boolean estaAbierta() {
		return this.estaAbierta;
	}
	
	public void cerrar(Integer clave) {
		if(this.estaAbierta) {
			this.clave = clave;
			this.estaAbierta = false;
		}
	}
	
	public void abrir(Integer clave) {
		if(this.clave.equals(clave)) {
			this.estaAbierta = true;
			this.intentos = 0;
		} else 
			this.intentos++;
			bloqueado();
	}
	
	private Boolean bloqueado() {
		if(this.intentos>=LIMITE_INTENTOS) {
			this.bloqueada = true;
		}
		return this.bloqueada;
	}
	public Boolean estaBloqueada() {
		return this.bloqueada;
	}
	

}
