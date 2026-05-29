package com.krakedev.artesanal.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Maquina;

public class TestServirCervezaAI {

	// Tolerancia para comparar valores double
	private static final double DELTA = 0.0001;

	/*
	 * Valida que:
	 * - Si existe suficiente cerveza, la maquina sirva correctamente
	 * - Se descuente la cantidad servida
	 * - Retorne el valor correcto a pagar
	 * 
	 * Usa el constructor con capacidad maxima personalizada
	 */
	@Test
	public void testServirCervezaCorrectamente() {

		Maquina maquina = new Maquina(
				"Pilsener",
				"Cerveza rubia",
				0.05,
				5000,
				"A001"
		);

		maquina.setCantidadActual(1000);

		double valor = maquina.servirCerveza(200);

		// 200 * 0.05 = 10
		assertEquals(10.0, valor, DELTA);

		// Debe descontar los 200 ml servidos
		assertEquals(800.0, maquina.getCantidadActual(), DELTA);
	}

	/*
	 * Valida que:
	 * - Si la cantidad solicitada es exactamente igual
	 *   a la disponible, la maquina pueda servirla
	 * - La cantidad actual quede en 0
	 */
	@Test
	public void testServirCantidadExactaDisponible() {

		Maquina maquina = new Maquina(
				"IPA",
				"Cerveza amarga",
				0.08,
				3000
				,"B001"
		);

		maquina.setCantidadActual(500);

		double valor = maquina.servirCerveza(500);

		// 500 * 0.08 = 40
		assertEquals(40.0, valor, DELTA);

		// Toda la cerveza fue servida
		assertEquals(0.0, maquina.getCantidadActual(), DELTA);
	}

	/*
	 * Valida que:
	 * - Si no existe suficiente cerveza, no sirva nada
	 * - Retorne 0
	 * - La cantidad actual no cambie
	 * 
	 * Usa el constructor con capacidad por defecto
	 */
	@Test
	public void testNoServirPorCantidadInsuficiente() {

		Maquina maquina = new Maquina(
				"Stout",
				"Cerveza negra",
				0.10
				,"C001"
		);

		maquina.setCantidadActual(300);

		double valor = maquina.servirCerveza(500);

		// No debe cobrar nada
		assertEquals(0.0, valor, DELTA);

		// La cantidad actual no debe modificarse
		assertEquals(300.0, maquina.getCantidadActual(), DELTA);
	}

	/*
	 * Valida que:
	 * - Si la maquina no tiene cerveza disponible,
	 *   no pueda servir
	 * - Retorne 0
	 * - La cantidad actual permanezca en 0
	 */
	@Test
	public void testNoServirCuandoMaquinaEstaVacia() {

		Maquina maquina = new Maquina(
				"Lager",
				"Cerveza suave",
				0.06
				,"D001"
		);

		double valor = maquina.servirCerveza(100);

		assertEquals(0.0, valor, DELTA);

		assertEquals(0.0, maquina.getCantidadActual(), DELTA);
	}

	/*
	 * Valida que:
	 * - Si se sirve una cantidad pequeña,
	 *   el valor calculado sea correcto
	 * - Se actualice correctamente la cantidad restante
	 */
	@Test
	public void testServirCantidadPequena() {

		Maquina maquina = new Maquina(
				"Porter",
				"Cerveza tostada",
				0.12,
				2000
				,"E001"
		);

		maquina.setCantidadActual(100);

		double valor = maquina.servirCerveza(50);

		// 50 * 0.12 = 6
		assertEquals(6.0, valor, DELTA);

		assertEquals(50.0, maquina.getCantidadActual(), DELTA);
	}
}