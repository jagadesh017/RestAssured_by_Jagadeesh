package tests;

import com.github.javafaker.Faker;
import endpoints.UserEndPoints;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloads.User;

public class UserTests {
    Faker faker;
    User userPayload;

    @BeforeClass
    public void setupData() {
        faker = new Faker();
        userPayload = new User();
        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

    }

    @Test
    public void testGetUser() {
        Response response = UserEndPoints.readUser(userPayload.getUsername());
        response.then().log().all();
        if (response.statusCode() == 200) {
            System.out.println("User retrieved successfully");
        }

    }

    @Test(priority = 1)
    public void testUpdateUser() {

        Response response = UserEndPoints.createUser(userPayload);
        response.then().log().all();
        if (response.statusCode() == 201) {
            System.out.println("User created successfully");
        }
    }

    @Test
    public void testPutUser() {
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());

        Response response = UserEndPoints.updateUser(userPayload, userPayload.getUsername());
        response.then().log().all();
        if (response.statusCode() == 200) {
            System.out.println("User updated successfully");
        }

    }

    @Test
    public void testDeleteUser() {
        Response response = UserEndPoints.deleteUser(userPayload.getUsername());
        response.then().log().all();
        if (response.statusCode() == 200) {
            System.out.println("User deleted successfully");

        }
    }
}
