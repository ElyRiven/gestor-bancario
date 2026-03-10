package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target CAMPO_IDENTIFICACION = Target.the("campo de identificación")
	    .locatedBy("//input[@id='numeroIdentificacion']");

    public static final Target CAMPO_NOMBRE_COMPLETO = Target.the("campo de nombre completo")
	    .locatedBy("//input[@id='nombre']");

    public static final Target CAMPO_CORREO_ELECTRONICO = Target.the("campo de correo electrónico")
	    .locatedBy("//input[@id='correo']");

    public static final Target BOTON_REGISTRAR_USUARIO = Target.the("botón registrar usuario")
	    .locatedBy("//button[@id='registrarUsuario']");

}
