import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.jsoup.Jsoup;

public class API_Lesson01 {
    public static void main(String[] args) throws JsonProcessingException {
        RestAssured.baseURI = "https://automationexercise.com";
        ObjectMapper mapper = new ObjectMapper();
        Response response = RestAssured
                .given()
                .request("GET","/api/productsList");
//        covert html to String
        String htmlString = response.asString();
//        Get json from body
        String jsonString  = Jsoup.parse(htmlString).body().text();
        JsonNode root = mapper.readTree(jsonString);
//        System.out.println(root);
        System.out.println(
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(root)
        );
    }
}
