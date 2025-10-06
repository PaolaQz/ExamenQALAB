package com.nttdata.steps;

import com.google.gson.JsonObject;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.rest.SerenityRest;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static net.serenitybdd.rest.SerenityRest.restAssuredThat;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class CrearOrdenStep {

    private static String CREATE_ORDER = "https://petstore.swagger.io/v2/store/order";
    private static String Payload;

    @Step("Crear Orden")
    public void CrearOrden(int id, int petId, int quantity, String shipDate, String status, String complete){

        Payload = "{\n" +
                "  \"id\": "+id+",\n" +
                "  \"petId\": "+petId+",\n" +
                "  \"quantity\": "+quantity+",\n" +
                "  \"shipDate\": \""+shipDate+"\",\n" +
                "  \"status\": \""+status+"\",\n" +
                "  \"complete\": "+complete+"\n" +
                "}";
        SerenityRest.given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .body(Payload)
                .log().all()
                .post(CREATE_ORDER)
                .then()
                .log().all()
                ;

    }

    public void validarCodigoRespuesta(int satusCode){
        System.out.println("status del Response: "+lastResponse().statusCode());
        assertThat(lastResponse().statusCode(),is(satusCode));

    }

    public void ValidarCampoIdNoNulo(){

        String id = lastResponse().jsonPath().getString("id");
        System.out.println("valor del campo id del Response: "+id);
        assertThat(id,notNullValue());
        ConsultarOrdenStep d = new ConsultarOrdenStep();
        d.consultarOrden(Integer.parseInt(id));

    }
    public void ValidarCampoStatusNoNulo(){
        String status = lastResponse().jsonPath().getString("status");
        System.out.println("valor del campo status del Response : "+status);
        assertThat(status,notNullValue());

    }

    public void CompararIdStatusPayload(){
        String idResp = lastResponse().jsonPath().getString("id");
        String statusResp = lastResponse().jsonPath().getString("status");

        JsonPath jsonPayload = new JsonPath(Payload);
        String idPay = jsonPayload.getString("id");
        String statusPay = jsonPayload.getString("status");

        System.out.println("valor del campo id del Payload : "+idPay);
        System.out.println("valor del campo id del Response : "+idResp);

        System.out.println("valor del campo status del Payload : "+statusPay);
        System.out.println("valor del campo status del Response : "+statusResp);

        assertThat(idResp,is(idPay));
        assertThat(statusPay,is(statusPay));

    }

}
