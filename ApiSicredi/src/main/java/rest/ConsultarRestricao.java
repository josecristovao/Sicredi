package rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import java.util.ArrayList;
import java.util.List;

import org.hamcrest.Matchers;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;

public class ConsultarRestricao {

	@BeforeClass
	public static void setup() {
		RestAssured.baseURI = "http://localhost/api/v1/restricoes";
		RestAssured.port = 8080;
		RestAssured.basePath = "";
		
		
//		RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
//		reqBuilder.log(LogDetail.ALL);
//	//	reqSpec = reqBuilder.build();
//		
//		ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
//		resBuilder.expectStatusCode(200);
//	//	resSpec = resBuilder.build();
//		
		
		
	}
	
	
	
	
	
	
	
	@Test
	public void consultarCPFComRestricao() {
		given()
		.when()
			.get("/97093236014")
		.then()
		.log().all()
		.statusCode(200)
		.body("mensagem", Matchers.is("O CPF 97093236014 tem restrição"))
		;
	}
	
	@Test
	public void consultarCPFSemRestricao() {
		given()
		.when()
			.get("/97093236019")
		.then()
		.log().all()
		.statusCode(204)
		.body(Matchers.is(""))
		;
	}
	
	
}
