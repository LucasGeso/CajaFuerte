package ar.edu.unlam.pb2.caja;

import static org.junit.Assert.*;

import org.junit.Test;

public class CajaFuerteTest {

	@Test
	public void construccionCajaFuerteDeFormaCorrecta() {
		CajaFuerte caja = new CajaFuerte();
		assertNotNull(caja);	
	}
	
	@Test
	public void seCreaLaCajaFuerteYEstaAbierta() {
		CajaFuerte caja = new CajaFuerte();
		Boolean abierta = caja.estaAbierta();
		assertTrue(abierta);	
	}
	

	@Test
	public void queAlCerrarLaCajaFuerteEstaCerrada() {
		CajaFuerte caja = new CajaFuerte();
		caja.cerrar(1234);
		Boolean abierta = caja.estaAbierta();
		assertFalse(abierta);
	}

	@Test
	public void queLaCajaFuerteAbraConElCodigoCorrecto() {
		CajaFuerte caja = new CajaFuerte();
		caja.cerrar(1234);
		caja.abrir(1234);
		Boolean esperado = true;
		Boolean obtenido = caja.estaAbierta();
		assertEquals(esperado, obtenido);
		
	}

	
	@Test
	public void queLaCajaNoSePuedaVolverACerrarCuandoYaTieneUnCodigo() {
		CajaFuerte caja = new CajaFuerte();
		Boolean esperado = true;
		caja.cerrar(1234);
		caja.cerrar(4234);
		caja.abrir(1234);
		Boolean obtenido = caja.estaAbierta();
		assertEquals(esperado, obtenido);
		

	}

	@Test
	public void queLaCajaFuerteEsteBloqueadaLuegoDeTresIntentosFallidosDeApertura() {
		CajaFuerte caja = new CajaFuerte();
		Boolean esperado = true;
		caja.cerrar(1234);
		caja.abrir(1264);
		caja.abrir(8546);
		caja.abrir(4361);
		Boolean obtenido = caja.estaBloqueada();
		assertEquals(esperado, obtenido);

	}
	
	@Test
	public void queLuegoDeLaAperturaCorrectaSeRestaurenLosIntentosFallidos() {
		CajaFuerte caja = new CajaFuerte();
		Boolean esperado = false;
		caja.cerrar(1234);
		caja.abrir(1264);
		caja.abrir(8546);
		caja.abrir(1234);
		caja.cerrar(8888);
		caja.abrir(7575);
		Boolean obtenido = caja.estaBloqueada();
		assertEquals(esperado, obtenido);

	}
}
