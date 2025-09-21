import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;

public class BooksAPI {
    public List<Books> getBooksFromAPI() {
        Response response = RestAssured.given()
                .baseUri("https://demoqa.com")
                .when()
                .get("/BookStore/v1/Books")
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.jsonPath().getList("books", Books.class);
    }

    public List<String> getBooksTitles() {
        List<Books> books = getBooksFromAPI();

        return books.stream().map(Books::getTitle).toList();
    }
}
