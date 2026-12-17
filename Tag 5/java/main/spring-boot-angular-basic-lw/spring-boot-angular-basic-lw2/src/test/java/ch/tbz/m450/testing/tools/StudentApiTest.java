package ch.tbz.m450.testing.tools;

import ch.tbz.m450.testing.tools.repository.StudentRepository;
import ch.tbz.m450.testing.tools.repository.entities.Student;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.datasource.url=jdbc:h2:mem:student-api-test")
class StudentApiTest {

    @LocalServerPort
    private int port;

    @Autowired
    private StudentRepository repository;

    @BeforeEach
    void resetDatabase() {
        repository.deleteAll();
    }

    @Test
    void getStudentsReturnsSavedStudent() {
        Student student = repository.save(new Student("Anna", "anna@tbz.ch"));

        given().port(port)
                .when().get("/students")
                .then().log().ifValidationFails()
                .statusCode(200)
                .contentType(ContentType.JSON)
                //This part was done with help from AI
                .body("size()", equalTo(1))
                .body("[0].id", equalTo((int) student.getId()))
                .body("[0].name", equalTo("Anna"))
                .body("[0].email", equalTo("anna@tbz.ch"));
    }

    @Test
    void postStudentsCreatesStudent() {
        given().port(port)
                .contentType(ContentType.JSON)
                //This part was done with the help of AI
                .body("""
                        {"name":"Luca","email":"luca@tbz.ch"}
                        """)
                .when().post("/students")
                .then().log().ifValidationFails()
                .statusCode(200);

        assertEquals(1L, repository.count());
        Student saved = repository.findAll().iterator().next();
        assertEquals("Luca", saved.getName());
        assertEquals("luca@tbz.ch", saved.getEmail());
        assertTrue(saved.getId() > 0);
    }
}
