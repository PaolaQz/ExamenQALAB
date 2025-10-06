package com.nttdata.glue;

import com.google.gson.JsonObject;
import com.nttdata.steps.CrearOrdenStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Step;
import net.thucydides.core.annotations.Steps;

public class CrearOrdenStepDef {
    @Steps

    CrearOrdenStep crearOrden;

    @When("creo una orden con id {int}, petId {int}, quantity {int} , shipDate {string}, status {string}, complete {string}")
    public void creoUnaOrdenConIdPetIdQuantityShipDateStatusComplete(int id, int petId, int quantity, String shipDate, String status, String complete) {
        crearOrden.CrearOrden(id,petId,quantity,shipDate,status,complete);

    }

    @Then("el codigo de respuesta es {int}")
    public void elCodigoDeRespuestaEs(int statusCode) {
        crearOrden.validarCodigoRespuesta(statusCode);

    }


    @And("el campo id del Response no debe ser nulo")
    public void elCampoIdDelResponseNoDebeSerNulo() {
        crearOrden.ValidarCampoIdNoNulo();
    }

    @And("el campo status del Response no debe ser nulo")
    public void elCampoStatusDelResponseNoDebeSerNulo() {
        crearOrden.ValidarCampoStatusNoNulo();
    }

    @And("el campo id y status deben coincidir con el payload")
    public void elCampoIdYStatusDebenCoincidirConElPayload() {
        crearOrden.CompararIdStatusPayload();
    }
}
