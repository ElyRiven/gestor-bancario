package com.banco.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.actors.OnStage;
import io.cucumber.java.en.Then;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.CoreMatchers.containsString;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

import com.banco.hooks.AbrirNavegador;
import com.banco.questions.ConfirmacionCreacionCuenta;
import com.banco.tasks.CrearCuenta;
import com.banco.tasks.RegistrarUsuario;
import com.banco.utils.Constantes;

import io.cucumber.java.en.And;

public class RegistroStepDefinitions {

	@Given("que el usuario accede por primera vez al sistema bancario")
	public void usuarioAccedePorPrimeraVez() {
		OnStage.theActorCalled(Constantes.ACTOR).attemptsTo(
			AbrirNavegador.abrirUrl(Constantes.URL)
		);
	}

	@And("completa el formulario de registro con sus datos personales válidos como {string}, {string} y {string} válidos")
	public void completaFormularioRegistro(String numeroIdentificacion, String nombreCompleto, String correo) {		
		Serenity.setSessionVariable("nombreUsuario").to(nombreCompleto);
		Serenity.setSessionVariable("correo").to(correo);
		theActorInTheSpotlight().attemptsTo(
			RegistrarUsuario.crearUsuario(numeroIdentificacion, nombreCompleto, correo)
		);
	}

	@When("solicita la apertura de una nueva cuenta bancaria indicando {string} el {string} y el {string} requerido")
	public void solicitaAperturaCuenta(String numeroCuenta, String tipoCuenta, String saldoInicial) {		
		String nombre = Serenity.sessionVariableCalled("nombreUsuario");
		String correo = Serenity.sessionVariableCalled("correo");
		String nombreTitular = nombre + " - " + correo;
		theActorInTheSpotlight().attemptsTo(
			CrearCuenta.registrarCuenta(numeroCuenta, tipoCuenta, saldoInicial, nombreTitular)
		);
	}

	@Then("el sistema crea la cuenta bancaria asociada al usuario, mostrando un mensaje de confirmación de apertura exitosa")
	public void elSistemaCreaCuentaYConfirmaApertura() {
		theActorInTheSpotlight().should(
			seeThat(ConfirmacionCreacionCuenta.esMostrada(),
			containsString(Constantes.MENSAJE_CONFIRMACION_CREACION_CUENTA)));
	}
}
