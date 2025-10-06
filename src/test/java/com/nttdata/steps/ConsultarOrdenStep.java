package com.nttdata.steps;

import com.google.gson.JsonObject;
import com.nttdata.model.Mascota;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.rest.SerenityRest.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class ConsultarOrdenStep {
    private String URL_BASE = "https://petstore.swagger.io/v2/store/";


    public void consultarOrden(int idOrder){
        Response response = given()
                .baseUri(URL_BASE)
                .log().all()
                .when()
                .get("order/" + idOrder);

        String message = response.body().asString();
        System.out.println(message);
    }
    public void validarCodigoRespuesta (int statusCode){
        assertThat(lastResponse().statusCode(), is(statusCode));
    }
}
