package com.nttdata.glue;

import com.nttdata.steps.ConsultarOrdenStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ConsultarOrdenStepDef {
    @Steps
    ConsultarOrdenStep consultarOrden;

    @Given("estoy en la pagina de Ordenes")
    public void estoyEnLaPaginaDeOrdenes() {

    }


    @When("hago la consulta por orden id {int}")
    public void hagoLaConsultaPorOrdenId(int idOrden) {
        consultarOrden.consultarOrden(idOrden);
    }

    @Then("el codigo de la respuesta es {int}")
    public void elCodigoDeLaRespuestaEs(int statusCode) {
        consultarOrden.validarCodigoRespuesta(statusCode);
    }
}
