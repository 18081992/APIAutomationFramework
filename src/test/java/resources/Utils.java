package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils {
    static RequestSpecification requestSpecification;
    ResponseSpecification responseSpecification;
    JsonPath jsonPath;

    public RequestSpecification requestSpecification() throws IOException {
        if(requestSpecification==null) {
            PrintStream log = new PrintStream(new FileOutputStream("log.txt"));
            requestSpecification = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl")).addQueryParam("key", "qaclick123").
                    setContentType(ContentType.JSON).addFilter(RequestLoggingFilter.logRequestTo(log)).
                    addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
            return requestSpecification;
        }
        return requestSpecification;
    }

    public ResponseSpecification responseSpecification() {
        responseSpecification = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
        return responseSpecification;
    }

    public static String getGlobalValue(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\Pravin Dhas\\APIAutomation\\APIAutomation\\src\\test\\java\\resources\\global.properties");
        prop.load(fis);
        return prop.getProperty(key);
    }

    public String getJsonPath(Response response, String key){
        String resp = response.asString();
        jsonPath=new JsonPath(resp);
        return jsonPath.get(key).toString();
    }

}
